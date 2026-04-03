package com.result.view.result_viewer.entity;

import com.sun.jdi.PrimitiveValue;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="result_viewer_student")
public class Student {
    @Id
    private String id;
    private String name;
    private String fatherName;
    private String gender;
    private  String rollNumber;
    private  String standard;
    private String email;
    private String address;
    private String schoolName;
    private String photoName;
    private LocalDate dateOfBirth;
    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Mark> marks=new ArrayList<>();

}
