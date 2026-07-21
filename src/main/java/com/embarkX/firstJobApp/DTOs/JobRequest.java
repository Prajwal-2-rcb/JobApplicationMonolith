package com.embarkX.firstJobApp.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobRequest {

    @NotBlank(message = "Title is mandatory")
    private String title;

    @NotBlank(message = "Description is mandatory")
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Minimum salary is mandatory")
    @Positive(message = "Minimum salary must be a positive number")
    private Double minSalary;

    @NotNull(message = "Maximum salary is mandatory")
    @Positive(message = "Maximum salary must be a positive number")
    private Double maxSalary;

    @NotBlank(message = "Location is mandatory")
    private String location;

    @NotNull(message = "Company Id is mandatory")
    private Long companyId;


}
