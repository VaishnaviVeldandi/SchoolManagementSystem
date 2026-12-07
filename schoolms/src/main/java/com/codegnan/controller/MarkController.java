package com.codegnan.controller;


import com.codegnan.dto.request.MarkRequest;
import com.codegnan.dto.request.MarkUpdateRequest;
import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.MarkResponse;
import com.codegnan.service.MarkService;


import jakarta.validation.Valid;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/marks")
public class MarkController {


    private static final Logger log = LoggerFactory.getLogger(MarkController.class);


    private final MarkService markService;


    public MarkController(MarkService markService) {
        this.markService = markService;
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<MarkResponse>>> getAllMarks(
            @RequestParam(required = false) Integer studentId,
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) Integer examId,
            @RequestParam(required = false) Integer minScore) {


        log.info("GET /api/marks — filters: studentId={}, subjectId={}, examId={}, minScore={}",
                studentId, subjectId, examId, minScore);


        List<MarkResponse> marks = markService.getAllMarks(studentId, subjectId, examId, minScore);


        return ResponseEntity.ok(ApiResponse.success(marks, marks.size()));
    }


    @GetMapping("/{markId}")
    public ResponseEntity<ApiResponse<MarkResponse>> getMarkById(
            @PathVariable Integer markId) {


        log.info("GET /api/marks/{}", markId);


        return ResponseEntity.ok(ApiResponse.success(markService.getMarkById(markId)));
    }


    @PostMapping
    public ResponseEntity<ApiResponse<MarkResponse>> createMark(
            @Valid @RequestBody MarkRequest request) {


        log.info("POST /api/marks");


        MarkResponse created = markService.createMark(request);


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Mark recorded successfully.", created));
    }


    @PutMapping("/{markId}")
    public ResponseEntity<ApiResponse<MarkResponse>> updateMark(
            @PathVariable Integer markId,
            @Valid @RequestBody MarkUpdateRequest request) {


        log.info("PUT /api/marks/{}", markId);


        MarkResponse updated = markService.updateMark(markId, request);


        return ResponseEntity.ok(ApiResponse.success("Mark updated successfully.", updated));
    }


    @DeleteMapping("/{markId}")
    public ResponseEntity<ApiResponse<Void>> deleteMark(
            @PathVariable Integer markId) {


        log.info("DELETE /api/marks/{}", markId);


        markService.deleteMark(markId);


        return ResponseEntity.ok(
                ApiResponse.success("Mark with ID " + markId + " has been deleted successfully."));
    }
}

