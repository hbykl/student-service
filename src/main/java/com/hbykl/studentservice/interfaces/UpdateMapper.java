package com.hbykl.studentservice.interfaces;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.hbykl.studentservice.dto.StudentRequest;
import com.hbykl.studentservice.entity.Student;

@Mapper(componentModel = "spring")
public interface UpdateMapper {
    Student updateStudent(StudentRequest request, @MappingTarget Student student);
}
