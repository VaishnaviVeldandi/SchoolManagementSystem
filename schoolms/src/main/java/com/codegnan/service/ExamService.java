package com.codegnan.service;
import java.util.List;
import com.codegnan.dto.request.ExamRequest;
import com.codegnan.dto.response.ExamResponse;
import com.codegnan.entity.Exam;
public interface ExamService {
   List<ExamResponse> getAllExams(boolean sortByDate);
   ExamResponse getExamById(Integer examId);
   ExamResponse createExam(ExamRequest request);
   ExamResponse updateExam(Integer examId, ExamRequest request);
   void deleteExam(Integer examId);
   Exam findExamOrThrow(Integer examId);
}

