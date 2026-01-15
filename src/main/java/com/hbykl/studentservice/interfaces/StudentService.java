package com.hbykl.studentservice.interfaces;

import java.util.List;

import com.hbykl.studentservice.dto.StudentRequest;
import com.hbykl.studentservice.dto.StudentResponse;

public interface StudentService {
    StudentResponse save(StudentRequest request);

    List<StudentResponse> getAll();

    StudentResponse getById(Long id);

    void delete(Long id);

    StudentResponse update(Long id, StudentRequest request);
}
