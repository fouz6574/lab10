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
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name cannot be empty")
    @Size(min = 4, message = "must be more than 4 letters")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "must be only letters and spaces")
    @Column(columnDefinition = "varchar(50) not null")
    private String name;

    @NotEmpty(message = "email cannot be empty")
    @Email(message = "invalid email")
    @Column(columnDefinition = "varchar(50) not null")
    private String email;

    @NotEmpty(message = "password cannot be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;

    @NotNull(message = "age cannot be null")
    @Min(value = 21, message = "age must be at least 21")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "role cannot be empty")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "must be JOB_SEEKER or EMPLOYER")
    @Column(columnDefinition = "varchar(15) not null")
    private String role;
}



























