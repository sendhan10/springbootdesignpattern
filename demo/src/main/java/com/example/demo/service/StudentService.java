package com.example.demo.service;

import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.dto.responsedto.StudentResponseDto;
import com.example.demo.entity.Student;

import java.util.List;

public interface StudentService {


    void createStudent(StudentRequestDto studentRequestDto);

    void createStudent(String name, String email);

    List<StudentResponseDto> getStudent(StudentResponseDto studentResponseDto);
}
