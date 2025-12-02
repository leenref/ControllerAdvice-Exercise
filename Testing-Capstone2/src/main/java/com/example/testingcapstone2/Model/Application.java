package com.example.testingcapstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer applicationId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Tester id cannot be null")
    private Integer testerId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Product id cannot be null")
    private Integer productId;

    @Column(columnDefinition = "varchar(20) not null")
    @Pattern(regexp = "(?i)^(pending|approved|rejected)$")
    private String status;


    @Column(columnDefinition = "varchar(200)")
    @NotEmpty(message = "message must be filled")
    private String message;
}
