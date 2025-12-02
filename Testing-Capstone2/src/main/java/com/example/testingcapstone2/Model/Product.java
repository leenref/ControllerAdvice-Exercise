package com.example.testingcapstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "Name cannot be null")
    private String name;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "type cannot be null")
    private String type;

    @Column(columnDefinition = "varchar(500) not null")
    @NotEmpty(message = "type cannot be null")
    @Size(min=20,message = "description should be mor than 20")
    private String description;

    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Company id cannot be null")
    private Integer companyId;

    @Column(columnDefinition = "varchar(20) not null")
    @Pattern(regexp = "(?i)^(open|closed|in-testing|completed)$")
    private String status;






}
