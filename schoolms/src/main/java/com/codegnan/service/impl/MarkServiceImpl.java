package com.codegnan.service.impl;
import com.codegnan.constants.ErrorCodes;
import com.codegnan.dto.request.MarkRequest;
import com.codegnan.dto.request.MarkUpdateRequest;
import com.codegnan.dto.response.MarkResponse;
import com.codegnan.entity.Exam;
import com.codegnan.entity.Mark;
import com.codegnan.entity.Student;
import com.codegnan.entity.Subject;
import com.codegnan.exceptions.DuplicateMarkException;
import com.codegnan.exceptions.ResourceNotFoundException;
import com.codegnan.repository.MarkRepository;
import com.codegnan.service.ExamService;
import com.codegnan.service.MarkService;
import com.codegnan.service.StudentService;
import com.codegnan.service.SubjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class MarkServiceImpl implements MarkService {
   private final MarkRepository markRepository;
   private final StudentService studentService;
   private final SubjectService subjectService;
   private final ExamService examService;
   public MarkServiceImpl(MarkRepository markRepository,
                          StudentService studentService,
                          SubjectService subjectService,
                          ExamService examService) {
       this.markRepository = markRepository;
       this.studentService = studentService;
       this.subjectService = subjectService;
       this.examService = examService;
   }
   @Override
   @Transactional(readOnly = true)
   public List<MarkResponse> getAllMarks(Integer studentId, Integer subjectId,
                                         Integer examId, Integer minScore) {
       return markRepository.findWithFilters(studentId, subjectId, examId, minScore)
               .stream()
               .map(this::toMarkResponse)
               .collect(Collectors.toList());
   }
   @Override
   @Transactional(readOnly = true)
   public MarkResponse getMarkById(Integer markId) {
       return toMarkResponse(findMarkOrThrow(markId));
   }
   @Override
   @Transactional
   public MarkResponse createMark(MarkRequest request) {
       Student student = studentService.findStudentOrThrow(request.getStudentId());
       Subject subject = subjectService.findSubjectOrThrow(request.getSubjectId());
       Exam exam = examService.findExamOrThrow(request.getExamId());
       boolean duplicate = markRepository.existsByStudentStudentIdAndSubjectSubjectIdAndExamExamId(
               request.getStudentId(), request.getSubjectId(), request.getExamId());
       if (duplicate) {
           throw new DuplicateMarkException(
                   "A mark already exists for Student " + request.getStudentId() +
                           ", Subject " + request.getSubjectId() +
                           ", Exam " + request.getExamId() + ".");
       }
       Mark mark = new Mark();
       mark.setStudent(student);
       mark.setSubject(subject);
       mark.setExam(exam);
       mark.setScore(request.getScore());
       Mark saved = markRepository.save(mark);
       return toMarkResponse(saved);
   }
   @Override
   @Transactional
   public MarkResponse updateMark(Integer markId, MarkUpdateRequest request) {
       Mark mark = findMarkOrThrow(markId);
       mark.setScore(request.getScore());
       Mark updated = markRepository.save(mark);
       return toMarkResponse(updated);
   }
   @Override
   @Transactional
   public void deleteMark(Integer markId) {
       Mark mark = findMarkOrThrow(markId);
       markRepository.delete(mark);
   }
   @Override
   public Mark findMarkOrThrow(Integer markId) {
       return markRepository.findByIdWithDetails(markId)
               .orElseThrow(() -> new ResourceNotFoundException(
                       ErrorCodes.MARK_NOT_FOUND,
                       "Mark with ID " + markId + " does not exist."));
   }
   private MarkResponse toMarkResponse(Mark mark) {
       MarkResponse.StudentRef studentRef = new MarkResponse.StudentRef(
               mark.getStudent().getStudentId(),
               mark.getStudent().getFirstName() + " " + mark.getStudent().getLastName()
       );
       MarkResponse.SubjectRef subjectRef = new MarkResponse.SubjectRef(
               mark.getSubject().getSubjectId(),
               mark.getSubject().getSubjectName()
       );
       MarkResponse.ExamRef examRef = new MarkResponse.ExamRef(
               mark.getExam().getExamId(),
               mark.getExam().getExamName()
       );
       return new MarkResponse(
               mark.getMarkId(),
               studentRef,
               subjectRef,
               examRef,
               mark.getScore()
       );
   }
}

