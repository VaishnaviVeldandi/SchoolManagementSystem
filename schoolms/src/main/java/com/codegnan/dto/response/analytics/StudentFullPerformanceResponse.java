package com.codegnan.dto.response.analytics;
import java.util.List;
public class StudentFullPerformanceResponse {
   private StudentDetail student;
   private Double overallAverage;
   private Integer totalExamsAppeared;
   private List<ExamPerformance> performance;
   public StudentFullPerformanceResponse() {
   }
   public StudentFullPerformanceResponse(StudentDetail student, Double overallAverage,
                                         Integer totalExamsAppeared, List<ExamPerformance> performance) {
       this.student = student;
       this.overallAverage = overallAverage;
       this.totalExamsAppeared = totalExamsAppeared;
       this.performance = performance;
   }
   public StudentDetail getStudent() {
       return student;
   }
   public void setStudent(StudentDetail student) {
       this.student = student;
   }
   public Double getOverallAverage() {
       return overallAverage;
   }
   public void setOverallAverage(Double overallAverage) {
       this.overallAverage = overallAverage;
   }
   public Integer getTotalExamsAppeared() {
       return totalExamsAppeared;
   }
   public void setTotalExamsAppeared(Integer totalExamsAppeared) {
       this.totalExamsAppeared = totalExamsAppeared;
   }
   public List<ExamPerformance> getPerformance() {
       return performance;
   }
   public void setPerformance(List<ExamPerformance> performance) {
       this.performance = performance;
   }
   public static class StudentDetail {
       private Integer studentId;
       private String fullName;
       private Integer enrollmentYear;
       public StudentDetail() {
       }
       public StudentDetail(Integer studentId, String fullName, Integer enrollmentYear) {
           this.studentId = studentId;
           this.fullName = fullName;
           this.enrollmentYear = enrollmentYear;
       }
       public Integer getStudentId() {
           return studentId;
       }
       public void setStudentId(Integer studentId) {
           this.studentId = studentId;
       }
       public String getFullName() {
           return fullName;
       }
       public void setFullName(String fullName) {
           this.fullName = fullName;
       }
       public Integer getEnrollmentYear() {
           return enrollmentYear;
       }
       public void setEnrollmentYear(Integer enrollmentYear) {
           this.enrollmentYear = enrollmentYear;
       }
   }
   public static class ExamPerformance {
       private Integer examId;
       private String examName;
       private String examDate;
       private List<SubjectScore> subjects;
       private Integer examTotal;
       private Double examAverage;
       public ExamPerformance() {
       }
       public ExamPerformance(Integer examId, String examName, String examDate,
                              List<SubjectScore> subjects, Integer examTotal, Double examAverage) {
           this.examId = examId;
           this.examName = examName;
           this.examDate = examDate;
           this.subjects = subjects;
           this.examTotal = examTotal;
           this.examAverage = examAverage;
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
       public List<SubjectScore> getSubjects() {
           return subjects;
       }
       public void setSubjects(List<SubjectScore> subjects) {
           this.subjects = subjects;
       }
       public Integer getExamTotal() {
           return examTotal;
       }
       public void setExamTotal(Integer examTotal) {
           this.examTotal = examTotal;
       }
       public Double getExamAverage() {
           return examAverage;
       }
       public void setExamAverage(Double examAverage) {
           this.examAverage = examAverage;
       }
   }
   public static class SubjectScore {
       private String subjectName;
       private Integer score;
       private String status;
       public SubjectScore() {
       }
       public SubjectScore(String subjectName, Integer score, String status) {
           this.subjectName = subjectName;
           this.score = score;
           this.status = status;
       }
       public String getSubjectName() {
           return subjectName;
       }
       public void setSubjectName(String subjectName) {
           this.subjectName = subjectName;
       }
       public Integer getScore() {
           return score;
       }
       public void setScore(Integer score) {
           this.score = score;
       }
       public String getStatus() {
           return status;
       }
       public void setStatus(String status) {
           this.status = status;
       }
   }
}

