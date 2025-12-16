package com.example.demo.dto.responsedto;

import lombok.Getter;
import lombok.Setter;

public class StudentResponseDto {
    @Setter
    @Getter
    private Integer id;
    private String name;
    private String email;
    private String password = "********";

    public void setName(String name) {
    }

    public void setEmail(String email) {
    }

    public void setPassword(String password) {

    }
}
