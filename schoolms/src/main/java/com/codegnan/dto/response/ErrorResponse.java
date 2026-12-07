package com.codegnan.dto.response;
public class ErrorResponse {
   private String status;
   private String errorCode;
   private String message;
   private String timestamp;
   private String path;
   public ErrorResponse() {
       this.status = "error";
   }
   public ErrorResponse(String errorCode, String message, String timestamp, String path) {
       this.status = "error";
       this.errorCode = errorCode;
       this.message = message;
       this.timestamp = timestamp;
       this.path = path;
   }
   public ErrorResponse(String status, String errorCode, String message, String timestamp, String path) {
       this.status = status;
       this.errorCode = errorCode;
       this.message = message;
       this.timestamp = timestamp;
       this.path = path;
   }
   public String getStatus() {
       return status;
   }
   public String getErrorCode() {
       return errorCode;
   }
   public String getMessage() {
       return message;
   }
   public String getTimestamp() {
       return timestamp;
   }
   public String getPath() {
       return path;
   }
   public void setStatus(String status) {
       this.status = status;
   }
   public void setErrorCode(String errorCode) {
       this.errorCode = errorCode;
   }
   public void setMessage(String message) {
       this.message = message;
   }
   public void setTimestamp(String timestamp) {
       this.timestamp = timestamp;
   }
   public void setPath(String path) {
       this.path = path;
   }
}

