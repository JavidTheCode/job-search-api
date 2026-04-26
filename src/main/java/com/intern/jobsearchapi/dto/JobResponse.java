package com.intern.jobsearchapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.intern.jobsearchapi.enums.JobType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
@JsonPropertyOrder({
        "id",
        "title",
        "description",
        "jobType",
        "location",
        "publishedAt"
})
public class JobResponse {
    private UUID id;
    private String title;
    private String description;
    private String location;
    private JobType jobType;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime publishedAt;
}

