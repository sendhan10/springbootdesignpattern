package com.example.demo.dto.responsedto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDto {

    private Integer id;
    private String name;
    private String email;
    private String password = "********";
}

