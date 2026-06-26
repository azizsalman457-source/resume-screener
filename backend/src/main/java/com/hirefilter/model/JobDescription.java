package com.hirefilter.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobDescription {
    private Long id;

    @NotNull
    private String title;

    @NotNull
    private List<String> requiredSkills;

    private int minExperience;
}

