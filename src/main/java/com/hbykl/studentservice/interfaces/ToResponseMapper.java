package com.hbykl.studentservice.interfaces;

import org.mapstruct.Mapper;

import com.hbykl.studentservice.dto.StudentResponse;
import com.hbykl.studentservice.entity.Student;

@Mapper(componentModel = "spring")
public interface ToResponseMapper {
    StudentResponse studentToResponse(Student student);
}
