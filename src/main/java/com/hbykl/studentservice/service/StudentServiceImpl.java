package com.hbykl.studentservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hbykl.studentservice.dto.StudentRequest;
import com.hbykl.studentservice.dto.StudentResponse;
import com.hbykl.studentservice.entity.Student;
import com.hbykl.studentservice.interfaces.StudentService;
import com.hbykl.studentservice.interfaces.ToResponseMapper;
import com.hbykl.studentservice.interfaces.ToStudentMapper;
import com.hbykl.studentservice.interfaces.UpdateMapper;
import com.hbykl.studentservice.repositories.StudentRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ToResponseMapper toResponseMapper;
    private final ToStudentMapper toStudentMapper;
    private final UpdateMapper updateMapper;

    public StudentServiceImpl(StudentRepository studentRepository, ToResponseMapper toResponseMapper,
            ToStudentMapper toStudentMapper, UpdateMapper updateMapper) {
        this.studentRepository = studentRepository;
        this.toResponseMapper = toResponseMapper;
        this.toStudentMapper = toStudentMapper;
        this.updateMapper = updateMapper;
    }

    @Override
    public StudentResponse save(StudentRequest request) {
        Student student = toStudentMapper.requestToStudent(request);
        studentRepository.save(student);
        return toResponseMapper.studentToResponse(student);
    }

    @Override
    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream().map(toResponseMapper::studentToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse getById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id" + id));
        return toResponseMapper.studentToResponse(student);
    }

    @Override
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new EntityNotFoundException("student not found with id:" + id);
        }
        studentRepository.deleteById(id);

    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id" + id));
        updateMapper.updateStudent(request, student);
        studentRepository.save(student);
        return toResponseMapper.studentToResponse(student);
    }

}