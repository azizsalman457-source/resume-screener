package com.hirefilter.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resume {
    private Long id;
    private Long jobId;
    private String candidateName;
    private String resumeText;
}

