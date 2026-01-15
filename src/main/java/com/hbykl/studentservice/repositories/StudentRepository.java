package com.hbykl.studentservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hbykl.studentservice.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
