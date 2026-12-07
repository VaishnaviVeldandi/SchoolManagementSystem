package com.codegnan.controller;

import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.analytics.*;
import com.codegnan.service.ReportService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private static final Logger log = LoggerFactory.getLogger(ReportController.class);

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/exams/{examId}/leaderboard")
    public ResponseEntity<ApiResponse<ExamLeaderboardResponse>> getExamLeaderboard(
            @PathVariable Integer examId) {

        log.info("GET /api/reports/exams/{}/leaderboard", examId);

        ExamLeaderboardResponse leaderboard =
                reportService.getExamLeaderboard(examId);

        return ResponseEntity.ok(ApiResponse.success(leaderboard));
    }

    @GetMapping("/exams/summary")
    public ResponseEntity<ApiResponse<List<ExamSummaryResponse>>> getExamSummary(
            @RequestParam(required = false) Integer minTotalScore) {

        log.info("GET /api/reports/exams/summary — minTotalScore={}", minTotalScore);

        List<ExamSummaryResponse> summary =
                reportService.getExamSummary(minTotalScore);

        return ResponseEntity.ok(ApiResponse.success(summary, summary.size()));
    }

    @GetMapping("/students/compare")
    public ResponseEntity<ApiResponse<StudentCompareResponse>> compareStudents(
            @RequestParam Integer studentIdA,
            @RequestParam Integer studentIdB,
            @RequestParam(required = false) Integer examId) {

        log.info("GET /api/reports/students/compare — studentIdA={}, studentIdB={}, examId={}",
                studentIdA, studentIdB, examId);

        StudentCompareResponse comparison =
                reportService.compareStudents(studentIdA, studentIdB, examId);

        return ResponseEntity.ok(ApiResponse.success(comparison));
    }

    @GetMapping("/students/{studentId}/trend")
    public ResponseEntity<ApiResponse<StudentTrendResponse>> getStudentTrend(
            @PathVariable Integer studentId,
            @RequestParam(required = false) Integer subjectId) {

        log.info("GET /api/reports/students/{}/trend — subjectId={}", studentId, subjectId);

        StudentTrendResponse trend =
                reportService.getStudentTrend(studentId, subjectId);

        return ResponseEntity.ok(ApiResponse.success(trend));
    }
}

