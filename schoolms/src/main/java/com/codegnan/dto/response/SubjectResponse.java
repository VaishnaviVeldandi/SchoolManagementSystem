package com.codegnan.dto.response;
public class SubjectResponse {
   private Integer subjectId;
   private String subjectName;
   //  No-Args Constructor
   public SubjectResponse() {
   }
   //  All-Args Constructor
   public SubjectResponse(Integer subjectId, String subjectName) {
       this.subjectId = subjectId;
       this.subjectName = subjectName;
   }
   //  Getters & Setters
   public Integer getSubjectId() {
       return subjectId;
   }
   public void setSubjectId(Integer subjectId) {
       this.subjectId = subjectId;
   }
   public String getSubjectName() {
       return subjectName;
   }
   public void setSubjectName(String subjectName) {
       this.subjectName = subjectName;
   }
@Override
public String toString() {
return "SubjectResponse{" +
"subjectId=" + subjectId +
", subjectName='" + subjectName + '\'' +
'}';
 }
}
