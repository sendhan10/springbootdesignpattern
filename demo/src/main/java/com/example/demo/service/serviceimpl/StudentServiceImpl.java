package com.example.demo.service.serviceimpl;

import com.example.demo.dto.requestdto.StudentRequestDto;
import com.example.demo.dto.responsedto.StudentResponseDto;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public void createStudent(StudentRequestDto studentRequestDto) {
        Student student=new Student();
        student.setName(studentRequestDto.getName());
        student.setEmail(studentRequestDto.getEmail());
        student.setPassword(studentRequestDto.getPassword());
        studentRepository.save(student);

    }
    public List<StudentResponseDto> getStudent(StudentResponseDto studentResponseDto){
        List<Student> students=studentRepository.findAll();
        List<StudentResponseDto> studentResponseDtos=new ArrayList<>();
        for(Student student:students){
            StudentResponseDto dto=new StudentResponseDto();
            dto.setId(student.getId());
            dto.setName(student.getName());
            dto.setEmail(student.getEmail());
            studentResponseDtos.add(dto);
        }
        return studentResponseDtos;


    }

    @Override
    public void createStudent(String name, String email) {

    }


}
