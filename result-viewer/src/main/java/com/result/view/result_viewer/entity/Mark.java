package com.result.view.result_viewer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="result_viewer_marks")
public class Mark {
    @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String subjectName;
    private String marks;
    private  String maxMarks;
    private String feedback;
    private  String grade;
    @ManyToOne
    private Student student;

}
