package com.example.schoolmanagementsoftware.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class AddressModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Area must not be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String area;

    @NotEmpty(message = "Street must not be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String street;

    @NotNull(message = "Building number must not be null")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;

    @OneToOne(mappedBy = "address")
    @JsonIgnore
    private TeacherModel teacher;
}