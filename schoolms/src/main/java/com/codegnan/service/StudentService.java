package com.codegnan.service;

import java.util.List;


import com.codegnan.dto.request.StudentRequest;
import com.codegnan.dto.response.StudentResponse;
import com.codegnan.entity.Student;

public interface StudentService {
	List<StudentResponse> getAllStudents();
	StudentResponse getStudentById(Integer studentId);
	StudentResponse createStudent(StudentRequest request);
	StudentResponse updateStudent(Integer studentId,StudentRequest request);
	void deleteStudent(Integer studentId );
	Student findStudentOrThrow(Integer studentId);
}
