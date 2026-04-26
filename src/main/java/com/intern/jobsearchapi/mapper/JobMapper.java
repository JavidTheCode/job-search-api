package com.intern.jobsearchapi.mapper;

import com.intern.jobsearchapi.dto.JobResponse;
import com.intern.jobsearchapi.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {
    public JobResponse toResponse(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .jobType(job.getType())
                .publishedAt(job.getPublishedAt())
                .build();
    }
}
