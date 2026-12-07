package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.entity.Student;

public interface StudentRepository  extends JpaRepository<Student ,Integer>{

}
