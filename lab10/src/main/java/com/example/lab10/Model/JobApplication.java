package com.example.lab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "userId cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "jobPostId cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer jobPostId;

    @NotEmpty(message = "status cannot be empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String status;
}
