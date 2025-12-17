package com.example.demo.controller;

import com.example.demo.dto.CommonResponse;
import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<CommonResponse> createStudent(
            @RequestBody StudentRequestDto studentRequestDto) {

        studentService.createStudent(studentRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CommonResponse(
                        false,
                        "Student created successfully",
                        studentRequestDto.getName()
                ));
    }

    @GetMapping
    public CommonResponse getStudents() {
        return new CommonResponse(
                false,
                "Students fetched successfully",
                studentService.getStudents()
        );
    }

    @GetMapping("/{id}")
    public CommonResponse getStudentById(@PathVariable Integer id) {
        return new CommonResponse(
                false,
                "Student fetched by ID successfully",
                studentService.getStudentById(id)
        );
    }
}
