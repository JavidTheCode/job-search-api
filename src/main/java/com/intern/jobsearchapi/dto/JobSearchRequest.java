package com.intern.jobsearchapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobSearchRequest {
    @Size(max = 30)
    private String keyword;

    @Size(max = 30)
    private String location;

    private String type;

    @Min(0)
    private int page = 0;

    @Min(1)
    @Max(50)
    private int pageSize = 10;
}
