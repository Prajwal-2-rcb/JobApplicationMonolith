package com.embarkX.firstJobApp.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;


@Entity
@Table(name = "jobs")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Job {


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    private String description;

    private double minSalary;

    private double maxSalary;

    private String location;
}
