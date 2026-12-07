package com.codegnan.dto.request;
import jakarta.validation.constraints.NotBlank;
public class SubjectRequest {
   @NotBlank(message = "Subject name is required and must not be blank.")
   private String subjectName;
   //  No-Args Constructor
   public SubjectRequest() {
   }
   //  All-Args Constructor
   public SubjectRequest(String subjectName) {
       this.subjectName = subjectName;
   }
   //  Getter
   public String getSubjectName() {
       return subjectName;
   }
   // Setter
   public void setSubjectName(String subjectName) {
       this.subjectName = subjectName;
   }
}

