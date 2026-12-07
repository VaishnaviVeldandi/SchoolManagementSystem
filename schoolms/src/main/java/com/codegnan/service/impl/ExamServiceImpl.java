package com.codegnan.service.impl;

import com.codegnan.constants.ErrorCodes;
import com.codegnan.dto.request.ExamRequest;
import com.codegnan.dto.response.ExamResponse;
import com.codegnan.entity.Exam;
import com.codegnan.exceptions.ResourceConflictException;
import com.codegnan.exceptions.ResourceNotFoundException;
import com.codegnan.repository.ExamRepository;
import com.codegnan.repository.MarkRepository;
import com.codegnan.service.ExamService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final MarkRepository markRepository;

    public ExamServiceImpl(ExamRepository examRepository,
                           MarkRepository markRepository) {
        this.examRepository = examRepository;
        this.markRepository = markRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamResponse> getAllExams(boolean sortByDate) {
        List<Exam> exams = sortByDate
                ? examRepository.findAllByOrderByExamDateDesc()
                : examRepository.findAll();

        return exams.stream()
                .map(this::toExamResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ExamResponse getExamById(Integer examId) {
        return toExamResponse(findExamOrThrow(examId));
    }

    @Override
    @Transactional
    public ExamResponse createExam(ExamRequest request) {
        Exam exam = new Exam();
        exam.setExamName(request.getExamName().trim());
        exam.setExamDate(request.getExamDate());

        Exam saved = examRepository.save(exam);
        return toExamResponse(saved);
    }

    @Override
    @Transactional
    public ExamResponse updateExam(Integer examId, ExamRequest request) {
        Exam exam = findExamOrThrow(examId);
        exam.setExamName(request.getExamName().trim());
        exam.setExamDate(request.getExamDate());

        Exam updated = examRepository.save(exam);
        return toExamResponse(updated);
    }

    @Override
    @Transactional
    public void deleteExam(Integer examId) {
        Exam exam = findExamOrThrow(examId);

        long markCount = markRepository.countByExamExamId(examId);
        if (markCount > 0) {
            throw new ResourceConflictException(
                    ErrorCodes.EXAM_HAS_MARKS,
                    "Cannot delete Exam with ID " + examId +
                            " — it has " + markCount + " associated mark record(s). " +
                            "Remove all marks for this exam first.");
        }

        examRepository.delete(exam);
    }

    @Override
    public Exam findExamOrThrow(Integer examId) {
        return examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorCodes.EXAM_NOT_FOUND,
                        "Exam with ID " + examId + " does not exist."));
    }

    private ExamResponse toExamResponse(Exam exam) {
        return new ExamResponse(
                exam.getExamId(),
                exam.getExamName(),
                exam.getExamDate()
        );
    }
}

