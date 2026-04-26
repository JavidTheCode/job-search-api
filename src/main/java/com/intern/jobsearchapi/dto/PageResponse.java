package com.intern.jobsearchapi.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class PageResponse<T> {
    private List<T> items;
    private int page;
    private int pageSize;
    private int totalPages;
    private long totalElements;
    private boolean hasNext;
}
