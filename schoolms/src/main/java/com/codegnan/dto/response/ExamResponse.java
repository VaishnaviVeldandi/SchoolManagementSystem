package com.codegnan.dto.response;
import java.time.LocalDate;
public class ExamResponse {
   private Integer examId;
   private String examName;
   private LocalDate examDate;
   //  No-Args Constructor
   public ExamResponse() {
   }
   //  All-Args Constructor
   public ExamResponse(Integer examId, String examName, LocalDate examDate) {
       this.examId = examId;
       this.examName = examName;
       this.examDate = examDate;
   }
   //  Getters & Setters
   public Integer getExamId() {
       return examId;
   }
   public void setExamId(Integer examId) {
       this.examId = examId;
   }
   public String getExamName() {
       return examName;
   }
   public void setExamName(String examName) {
       this.examName = examName;
   }
   public LocalDate getExamDate() {
       return examDate;
   }
   public void setExamDate(LocalDate examDate) {
       this.examDate = examDate;
   }

@Override
public String toString() {
    return "ExamResponse{" +
            "examId=" + examId +
            ", examName='" + examName + '\'' +
            ", examDate=" + examDate +
            '}';
  }
}

