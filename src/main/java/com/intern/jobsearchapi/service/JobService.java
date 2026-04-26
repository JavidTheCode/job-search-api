package com.intern.jobsearchapi.service;

import com.intern.jobsearchapi.dto.JobResponse;
import com.intern.jobsearchapi.dto.JobSearchRequest;
import com.intern.jobsearchapi.dto.PageResponse;
import com.intern.jobsearchapi.entity.Job;
import com.intern.jobsearchapi.enums.JobType;
import com.intern.jobsearchapi.mapper.JobMapper;
import com.intern.jobsearchapi.repository.JobRepository;
import com.intern.jobsearchapi.specification.JobSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final JobMapper jobMapper;

    public PageResponse search(JobSearchRequest request) {
        JobType type = parseType(request.getType());

        Specification<Job> specification = Specification
                .where(JobSpecification.hasKeyWord(request.getKeyword()))
                .and(JobSpecification.hasLocation(request.getLocation()))
                .and(JobSpecification.hasType(type));

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getPageSize(),
                Sort.by("publishedAt").descending()
        );

        Page <Job> page = jobRepository.findAll(specification, pageable);

        List<JobResponse> items = page.getContent()
                .stream()
                .map(jobMapper::toResponse)
                .toList();

        return PageResponse.<JobResponse>builder()
                .items(items)
                .page(page.getNumber())
                .pageSize(page.getSize())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .hasNext(page.hasNext())
                .build();
    }

    public List<String> getSuggestions(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        Pageable pageable = PageRequest.of(0, 10);
        return jobRepository.findSuggestions(keyword.trim(), pageable);
    }

    private JobType parseType(String type) {
        if (type == null || type.isBlank()) {
            return null;
        }
        return JobType.valueOf(type.trim().toUpperCase());
    }
}
