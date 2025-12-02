package com.example.testingcapstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Tester {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer testerId;

    @Column(columnDefinition = "varchar(20) not null")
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

//unique
    @Column(columnDefinition = "varchar(50) not null ")
    @NotEmpty(message = "Email cannot be null")
    @Email(message = "Email must be valid")
    private String email;



    @Column(columnDefinition = "int not null")
    @NotNull(message = "Age cannot be null")
    @Min(18)
    private Integer age;

    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Country cannot be null")
    private String country;

    @Column(columnDefinition = "varchar(200)")
    private String interests;

}
