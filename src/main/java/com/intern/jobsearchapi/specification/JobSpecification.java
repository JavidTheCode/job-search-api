package com.intern.jobsearchapi.specification;

import com.intern.jobsearchapi.entity.Job;
import com.intern.jobsearchapi.enums.JobType;
import org.springframework.data.jpa.domain.Specification;

public class JobSpecification {
    public static Specification<Job> hasKeyWord(String keyword) {
        return (root, query, criteriaBuilder) -> {
            if (keyword == null || keyword.isBlank()) return null;

            String pattern = "%" + keyword.toLowerCase().trim() + "%";

            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), pattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), pattern)
            );
        };
    }
    public static Specification<Job> hasLocation(String location) {
        return (root, query, criteriaBuilder) -> {
            if (location == null || location.isBlank()) return null;

            return criteriaBuilder.equal(criteriaBuilder.lower(root.get("location")), location.toLowerCase());
        };
    }
    public static Specification<Job> hasType(JobType type) {
        return (root, query, criteriaBuilder) -> {
            if (type == null) return null;

            return criteriaBuilder.equal(root.get("type"), type);
        };
    }
}