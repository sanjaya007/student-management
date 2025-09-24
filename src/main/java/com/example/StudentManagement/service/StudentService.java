package com.example.StudentManagement.service;

import com.example.StudentManagement.dto.AddStudentRequestDto;
import com.example.StudentManagement.dto.StudentDto;

import java.net.URI;
import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudentById(Long id, Map<String, Object> updates);
}
