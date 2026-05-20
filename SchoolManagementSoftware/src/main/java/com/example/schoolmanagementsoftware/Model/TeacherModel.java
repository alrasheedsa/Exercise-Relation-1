package com.example.schoolmanagementsoftware.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TeacherModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must be not empty")
    @Size(min = 3, max = 40, message = "Name must be between 3 to 40 char")
    @Column(columnDefinition = "varchar(40) not null")
    private String name;

    @Column(columnDefinition = "int not null")
    @Positive(message = "Age must be positive number")
    @Min(18)
    private Integer age;

    @Column(columnDefinition = "varchar(50) not null")
    @Email(message = "Invalid Email")
    private String email;

    @NotNull(message = "salary must not be null")
    @Min(value = 0, message = "salary must be at least 0")
    @Column(columnDefinition = "decimal(10,2) not null")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private AddressModel address;
}