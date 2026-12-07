package com.codegnan.dto.response.analytics;
public class ExamSummaryResponse {
   private Integer examId;
   private String examName;
   private String examDate;
   private Long totalScoreSum;
   private Long studentsAppeared;
   public ExamSummaryResponse() {
   }
   public ExamSummaryResponse(Integer examId, String examName, String examDate,
                              Long totalScoreSum, Long studentsAppeared) {
       this.examId = examId;
       this.examName = examName;
       this.examDate = examDate;
       this.totalScoreSum = totalScoreSum;
       this.studentsAppeared = studentsAppeared;
   }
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
   public String getExamDate() {
       return examDate;
   }
   public void setExamDate(String examDate) {
       this.examDate = examDate;
   }
   public Long getTotalScoreSum() {
       return totalScoreSum;
   }
   public void setTotalScoreSum(Long totalScoreSum) {
       this.totalScoreSum = totalScoreSum;
   }
   public Long getStudentsAppeared() {
       return studentsAppeared;
   }
   public void setStudentsAppeared(Long studentsAppeared) {
       this.studentsAppeared = studentsAppeared;
   }
}



