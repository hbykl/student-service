package com.hbykl.studentservice.interfaces;

import org.mapstruct.Mapper;

import com.hbykl.studentservice.dto.StudentRequest;
import com.hbykl.studentservice.entity.Student;

@Mapper(componentModel = "spring")
public interface ToStudentMapper {
    Student requestToStudent(StudentRequest request);
}
