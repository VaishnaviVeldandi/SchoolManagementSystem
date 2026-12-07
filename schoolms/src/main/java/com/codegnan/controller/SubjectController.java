package com.codegnan.controller;
import com.codegnan.dto.request.SubjectRequest;
import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.SubjectResponse;
import com.codegnan.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
   private static final Logger log = LoggerFactory.getLogger(SubjectController.class);
   private final SubjectService subjectService;
   public SubjectController(SubjectService subjectService) {
       this.subjectService = subjectService;
   }
   @GetMapping
   public ResponseEntity<ApiResponse<List<SubjectResponse>>> getAllSubjects() {
       log.info("GET /api/subjects");
       List<SubjectResponse> subjects = subjectService.getAllSubjects();
       return ResponseEntity.ok(ApiResponse.success(subjects, subjects.size()));
   }
   @GetMapping("/{subjectId}")
   public ResponseEntity<ApiResponse<SubjectResponse>> getSubjectById(
           @PathVariable Integer subjectId) {
       log.info("GET /api/subjects/{}", subjectId);
       return ResponseEntity.ok(ApiResponse.success(subjectService.getSubjectById(subjectId)));
   }
   @PostMapping
   public ResponseEntity<ApiResponse<SubjectResponse>> createSubject(
           @Valid @RequestBody SubjectRequest request) {
       log.info("POST /api/subjects");
       SubjectResponse created = subjectService.createSubject(request);
       return ResponseEntity
               .status(HttpStatus.CREATED)
               .body(ApiResponse.success("Subject created successfully.", created));
   }
   @PutMapping("/{subjectId}")
   public ResponseEntity<ApiResponse<SubjectResponse>> updateSubject(
           @PathVariable Integer subjectId,
           @Valid @RequestBody SubjectRequest request) {
       log.info("PUT /api/subjects/{}", subjectId);
       SubjectResponse updated = subjectService.updateSubject(subjectId, request);
       return ResponseEntity.ok(ApiResponse.success("Subject updated successfully.", updated));
   }
   @DeleteMapping("/{subjectId}")
   public ResponseEntity<ApiResponse<Void>> deleteSubject(
           @PathVariable Integer subjectId) {
       log.info("DELETE /api/subjects/{}", subjectId);
       subjectService.deleteSubject(subjectId);
       return ResponseEntity.ok(
               ApiResponse.success("Subject with ID " + subjectId + " has been deleted successfully."));
   }
}

