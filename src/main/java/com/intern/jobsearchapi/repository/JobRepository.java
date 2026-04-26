package com.intern.jobsearchapi.repository;

import com.intern.jobsearchapi.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface JobRepository extends JpaRepository<Job, UUID>, JpaSpecificationExecutor<Job> {
    @Query("""
       select distinct j.title
       from Job j
       where lower(j.title) like lower(concat('%', :keyword, '%'))
       order by j.title
       """)
    List<String> findSuggestions(@Param("keyword") String keyword, Pageable pageable);
}
