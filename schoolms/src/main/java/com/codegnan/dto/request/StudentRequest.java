package com.codegnan.dto.request;

import jakarta.validation.constraints.*;

public class StudentRequest {

    @NotBlank(message = "FirstName is required and must not be blank.")
    private String firstName;

    @NotBlank(message = "LastName is required and must not be blank.")
    private String lastName;

    @NotNull(message = "Enrollment year is required.")
    @Min(value = 1990, message = "Enrollment year must be 1990 or later.")
    @Max(value = 2100, message = "Enrollment year must be 2100 or before")
    private Integer enrollmentYear;   // ✅ FIXED (no underscore)

    public StudentRequest() {}

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getEnrollmentYear() {   // ✅ FIXED
        return enrollmentYear;
    }

    public void setEnrollmentYear(Integer enrollmentYear) {  // ✅ FIXED
        this.enrollmentYear = enrollmentYear;
    }
}