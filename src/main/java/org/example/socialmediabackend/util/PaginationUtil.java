package org.example.socialmediabackend.util;

import org.example.socialmediabackend.dto.PaginatedResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
@Component
public class PaginationUtil {
    public <T, R> PaginatedResponseDto<R> mapPage(Page<T> page, Function<T, R> mapper) {
        List<R> mappedContent = page.getContent().stream()
                .map(mapper)
                .collect(Collectors.toList());

        return createPaginatedResponse(page, mappedContent);
    }

    public <T> PaginatedResponseDto<T> createPaginatedResponse(Page<?> page, List<T> mappedContent) {
        return PaginatedResponseDto.<T>builder()
                .content(mappedContent)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    public <T> PaginatedResponseDto<T> createPaginatedResponse(
            List<T> content,
            int pageNumber,
            int pageSize,
            long totalElements,
            int totalPages,
            boolean isLast) {
        return PaginatedResponseDto.<T>builder()
                .content(content)
                .pageNumber(pageNumber)
                .pageSize(pageSize)
                .totalElements(totalElements)
                .totalPages(totalPages)
                .last(isLast)
                .build();
    }
}