package com.example.testingcapstone2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reviewId;

    @Column(columnDefinition = "int not null")
    @NotNull
    private Integer testerId;

    @Column(columnDefinition = "int not null")
    @NotNull
    private Integer productId;

    @NotNull @Min(1) @Max(5)
    private Integer colorAccuracy;

    @NotNull @Min(1) @Max(5)
    private Integer usability;

    @NotNull @Min(1) @Max(5)
    private Integer quality;

    @NotNull @Min(1) @Max(5)
    private Integer durability;

    @Column(columnDefinition = "varchar(600) not null")
    @NotEmpty(message = "Review must be filled")
    @Size(min = 300, message = "Review must be at least 300 characters")
    private String fullReview;

    @Column(columnDefinition = "date not null")
    private LocalDate reviewDate;
}
