package com.codegnan.service;
import java.util.List;
import com.codegnan.dto.response.analytics.*;
public interface PerformanceService {
   StudentFullPerformanceResponse getFullPerformanceReport(Integer studentId);
   StudentExamScoresResponse getStudentPerformanceInExam(Integer studentId, Integer examId);
   List<SubjectAverageResponse> getSubjectAverages();
   List<TopPerformerResponse> getTopPerformers(Integer limit, Integer examId);
   PassFailReportResponse getPassFailReport(Integer examId, Integer passThreshold);
}
