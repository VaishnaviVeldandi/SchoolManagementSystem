package com.codegnan.service;


import com.codegnan.dto.response.analytics.*;


import java.util.List;


public interface ReportService {


    ExamLeaderboardResponse getExamLeaderboard(Integer examId);


    List<ExamSummaryResponse> getExamSummary(Integer minTotalScore);


    StudentCompareResponse compareStudents(Integer studentIdA, Integer studentIdB, Integer examId);


    StudentTrendResponse getStudentTrend(Integer studentId, Integer subjectId);
}

