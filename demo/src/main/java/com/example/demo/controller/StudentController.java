package com.example.demo.controller;

import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.dto.responsedto.StudentResponseDto;
import com.example.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @PostMapping("/createStudent" )
    public String createStudent(@RequestBody StudentRequestDto studentRequestDto){
        studentService.createStudent(studentRequestDto);
        return "Student created Successfully: " + studentRequestDto.getName();
    }
    @GetMapping("/getStudent")
    public List<StudentResponseDto> getStudent(StudentResponseDto studentResponseDto){
        return studentService.getStudent(studentResponseDto);
    }



}
