package com.codegnan.dto.response;
import com.fasterxml.jackson.annotation.JsonInclude;
/**
* Generic API response wrapper for all successful responses.
*/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
   private String status;
   private String message;
   private T data;
   private Integer totalCount;
   //  No-Args Constructor
   public ApiResponse() {
   }
   //  Getters
   public String getStatus() {
       return status;
   }
   public String getMessage() {
       return message;
   }
   public T getData() {
       return data;
   }
   public Integer getTotalCount() {
       return totalCount;
   }
   //  Setters
   public void setStatus(String status) {
       this.status = status;
   }
   public void setMessage(String message) {
       this.message = message;
   }
   public void setData(T data) {
       this.data = data;
   }
   public void setTotalCount(Integer totalCount) {
       this.totalCount = totalCount;
   }
   // ------------------------------------------------------------------
   // Static Factory Methods
   // ------------------------------------------------------------------
   //  Single object response
   public static <T> ApiResponse<T> success(T data) {
       ApiResponse<T> response = new ApiResponse<>();
       response.setStatus("success");
       response.setData(data);
       return response;
   }
   //  List response
   public static <T> ApiResponse<T> success(T data, int totalCount) {
       ApiResponse<T> response = new ApiResponse<>();
       response.setStatus("success");
       response.setData(data);
       response.setTotalCount(totalCount);
       return response;
   }
   // Create/Update response with message
   public static <T> ApiResponse<T> success(String message, T data) {
       ApiResponse<T> response = new ApiResponse<>();
       response.setStatus("success");
       response.setMessage(message);
       response.setData(data);
       return response;
   }
   //  Delete response (only message)
   public static <T> ApiResponse<T> success(String message) {
       ApiResponse<T> response = new ApiResponse<>();
       response.setStatus("success");
       response.setMessage(message);
       return response;
   }
}

