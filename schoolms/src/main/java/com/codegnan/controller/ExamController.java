package com.codegnan.controller;
import com.codegnan.dto.request.ExamRequest;
import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.ExamResponse;
import com.codegnan.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


// Logger import
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/exams")
public class ExamController {


    //  Logger manually create chesam
    private static final Logger log = LoggerFactory.getLogger(ExamController.class);


    //  final remove cheyakapothe constructor compulsory
    private final ExamService examService;


    //  Constructor manually create chesam (instead of @RequiredArgsConstructor)
    public ExamController(ExamService examService) {
        this.examService = examService;
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getAllExams(
            @RequestParam(name = "sort", required = false) String sort) {


        log.info("GET /api/exams, sort={}", sort);


        boolean sortByDate = "date".equalsIgnoreCase(sort);
        List<ExamResponse> exams = examService.getAllExams(sortByDate);


        return ResponseEntity.ok(ApiResponse.success(exams, exams.size()));
    }


    @GetMapping("/{examId}")
    public ResponseEntity<ApiResponse<ExamResponse>> getExamById(
            @PathVariable Integer examId) {


        log.info("GET /api/exams/{}", examId);


        return ResponseEntity.ok(
                ApiResponse.success(examService.getExamById(examId))
        );
    }


    @PostMapping
    public ResponseEntity<ApiResponse<ExamResponse>> createExam(
            @Valid @RequestBody ExamRequest request) {


        log.info("POST /api/exams");


        ExamResponse created = examService.createExam(request);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Exam created successfully.", created));
    }


    @PutMapping("/{examId}")
    public ResponseEntity<ApiResponse<ExamResponse>> updateExam(
            @PathVariable Integer examId,
            @Valid @RequestBody ExamRequest request) {


        log.info("PUT /api/exams/{}", examId);


        ExamResponse updated = examService.updateExam(examId, request);


        return ResponseEntity.ok(
                ApiResponse.success("Exam updated successfully.", updated)
        );
    }


    @DeleteMapping("/{examId}")
    public ResponseEntity<ApiResponse<Void>> deleteExam(
            @PathVariable Integer examId) {


        log.info("DELETE /api/exams/{}", examId);


        examService.deleteExam(examId);


        return ResponseEntity.ok(
                ApiResponse.success("Exam with ID " + examId + " has been deleted successfully.")
        );
    }
}

