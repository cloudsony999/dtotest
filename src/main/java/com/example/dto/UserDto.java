package com.example.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class UserDto {
    private Integer id;
    private String name;
    private String address;
    private int phone;
}
