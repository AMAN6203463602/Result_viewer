package com.result.view.result_viewer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RequestResultForm {
    @NotBlank(message = "Enter roll number")
    private String rollNumber;
    @NotNull(message = "Enter date of birth")
    @JsonFormat(pattern = "YYYY-MM-dd")
    private LocalDate dateOfBirth;
}
