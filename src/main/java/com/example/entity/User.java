package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="usertest")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
private Integer id;
private String name;
private String address;
private int phone;
}
