package com.example.testingcapstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer companyId;

    @Column(columnDefinition = "varchar(100) not null")
    @NotEmpty(message = "Name cannot be null")
    private String name;


    @Column(columnDefinition = "varchar(30) not null unique")
    @NotEmpty(message = "Username cannot be null")
    @Size(min = 5, message = "Username must be more than 4 characters")
    private String username;


    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Password cannot be null")
    @Size(min=9,message = "Password should be more than 8")
    private String password;


    @Column(columnDefinition = "varchar(80) not null unique")
    @Email(message = "Email must be valid")
    @NotEmpty(message = "Email cannot be null")
    private String email;

    @Column(columnDefinition = "varchar(100)")
    private String website;

    @Column(columnDefinition = "varchar(200)")
    private String description;

    @Column(columnDefinition = "varchar(100) not null")
    @NotEmpty(message = "Industry cannot be null")
    private String industry;

}
