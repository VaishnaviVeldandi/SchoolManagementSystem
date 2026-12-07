package com.codegnan.controller;

import com.codegnan.dto.request.StudentRequest;
import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.StudentResponse;
import com.codegnan.service.StudentService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    private final StudentService studentService;

    // 🔹 Constructor Injection (instead of @RequiredArgsConstructor)
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * 1. GET /api/students
     * Retrieve all students
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents() {
        log.info("GET /api/students");

        List<StudentResponse> students = studentService.getAllStudents();

        return ResponseEntity.ok(
                ApiResponse.success(students, students.size())
        );
    }

    /**
     * 2. GET /api/students/{studentId}
     * Retrieve student by ID
     */
    @GetMapping("/{studentId}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(
            @PathVariable Integer studentId) {

        log.info("GET /api/students/{}", studentId);

        StudentResponse student = studentService.getStudentById(studentId);

        return ResponseEntity.ok(
                ApiResponse.success(student)
        );
    }

    /**
     * 3. POST /api/students
     * Create new student
     */
    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(
            @Valid @RequestBody StudentRequest request) {

        log.info("POST /api/students");

        StudentResponse created = studentService.createStudent(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Student created successfully.", created));
    }

    /**
     * 4. PUT /api/students/{studentId}
     * Update existing student
     */
    @PutMapping("/{studentId}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @PathVariable Integer studentId,
            @Valid @RequestBody StudentRequest request) {

        log.info("PUT /api/students/{}", studentId);

        StudentResponse updated = studentService.updateStudent(studentId, request);

        return ResponseEntity.ok(
                ApiResponse.success("Student updated successfully.", updated)
        );
    }

    /**
     * 5. DELETE /api/students/{studentId}
     * Delete student
     */
    @DeleteMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(
            @PathVariable Integer studentId) {

        log.info("DELETE /api/students/{}", studentId);

        studentService.deleteStudent(studentId);

        return ResponseEntity.ok(
                ApiResponse.success("Student with ID " + studentId + " has been deleted successfully.")
        );
    }
}
