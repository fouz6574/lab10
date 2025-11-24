package com.example.lab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "title cannot be empty")
    @Size(min = 4, message = "must be more than 4 letters")
    @Column(columnDefinition = "varchar(100) not null")
    private String title;

    @NotEmpty(message = "description cannot be empty")
    @Column(columnDefinition = "varchar(500) not null")
    private String description;

    @NotEmpty(message = "location cannot be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String location;

    @NotNull(message = "salary cannot be null")
    @Column(columnDefinition = "double not null")
    private Double salary;


    @NotNull(message = "posting Date cannot be null")
    @Temporal(TemporalType.TIMESTAMP)
    @Column(columnDefinition = "datetime not null")
    private Date postingDate;


    @NotNull(message = "userId cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
}





















