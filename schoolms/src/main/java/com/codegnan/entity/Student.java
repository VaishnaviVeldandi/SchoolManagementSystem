package com.codegnan.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Student {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "student_id")
   private Integer studentId;
   @Column(name = "first_name", nullable = false, length = 50)
   private String firstName;
   @Column(name = "last_name", nullable = false, length = 50)
   private String lastName;
   @Column(name = "enrollment_year", nullable = false)
   private Integer enrollmentYear;
   public Student() {
   }
   public Student(String firstName, String lastName, Integer enrollmentYear) {
       this.firstName = firstName;
       this.lastName = lastName;
       this.enrollmentYear = enrollmentYear;
   }
   public Integer getStudentId() {
       return studentId;
   }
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
   public Integer getEnrollmentYear() {
       return enrollmentYear;
   }
   public void setEnrollmentYear(Integer enrollmentYear) {
       this.enrollmentYear = enrollmentYear;
   }
   @Override
   public String toString() {
       return "Student [studentId=" + studentId +
               ", firstName=" + firstName +
               ", lastName=" + lastName +
               ", enrollmentYear=" + enrollmentYear + "]";
   }
}

