package com.result.view.result_viewer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentForm {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Father name is required")
    private String fatherName;

    @NotNull(message = "Date of Birth is required")
    @JsonFormat(pattern = "YYY-MM-dd")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Address is required")
    private String address;
    @NotBlank(message = "School name is required")
    private String schoolName;

    @NotBlank(message = "Standard is required")
    private String standard;

    @NotBlank(message = "Roll number is required")
//    @Pattern(regexp = "^[0-9]+$", message = "Roll number must contain only digits")
    private String rollNumber;

    private String photoName;

    private List<MarksForm> marks=new ArrayList<>();
}
