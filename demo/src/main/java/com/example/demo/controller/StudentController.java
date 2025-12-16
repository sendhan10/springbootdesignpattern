package com.example.demo.controller;

import com.example.demo.dto.CommonResponse;
import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.dto.responsedto.StudentResponseDto;
import com.example.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public CommonResponse getStudent(){
        return new CommonResponse(false, "Student fetched Successfully", studentService.getStudent(new StudentResponseDto()));
    }
    @GetMapping("/getStudentsById/{id}")
    public ResponseEntity<CommonResponse> getStudentsById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false, "Student fetched by ID Successfully", id));
    }



}
