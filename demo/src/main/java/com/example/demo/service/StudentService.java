package com.example.demo.service;

import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.dto.responsedto.StudentResponseDto;

import java.util.List;

public interface StudentService {

    void createStudent(StudentRequestDto studentRequestDto);

    List<StudentResponseDto> getStudents();

    StudentResponseDto getStudentById(Integer id);
}
