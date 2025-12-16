package com.example.demo.dto.requestdto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class StudentRequestDto {
    private String name;
    private String email;
    private String password;

}
