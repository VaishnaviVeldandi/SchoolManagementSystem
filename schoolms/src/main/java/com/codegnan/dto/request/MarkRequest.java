package com.codegnan.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MarkRequest {
	@NotNull(message = "student ID is required")
	private Integer studentId;
	@NotNull(message = "subject ID is required")
	private Integer subjectId;
	@NotNull(message = "exam ID is required")
	private Integer examId;
	@NotNull(message = "score  is required")
	@Min(value = 0 , message = "Score must be atleast 0")
	@Max(value = 100 , message = "Score must not exceed 100 ")
	private Integer score;
	public MarkRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public Integer getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}
	public Integer getExamId() {
		return examId;
	}
	public void setExamId(Integer examId) {
		this.examId = examId;
	}
	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	 
}
