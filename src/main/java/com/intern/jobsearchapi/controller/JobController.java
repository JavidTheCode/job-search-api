package com.intern.jobsearchapi.controller;

import com.intern.jobsearchapi.dto.JobResponse;
import com.intern.jobsearchapi.dto.JobSearchRequest;
import com.intern.jobsearchapi.dto.PageResponse;
import com.intern.jobsearchapi.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;

    @GetMapping
    public PageResponse<JobResponse> search(@Valid @ModelAttribute JobSearchRequest request){
        return jobService.search(request);
    }

    @GetMapping("/suggestions")
    public List<String> getSuggestions(@RequestParam String keyword) {
        return jobService.getSuggestions(keyword);
    }
}
