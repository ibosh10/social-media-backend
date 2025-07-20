package org.example.socialmediabackend.mapper;

import org.example.socialmediabackend.dto.PaginatedResponseDto;
import org.mapstruct.*;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaginatedMapper {

    /**
     * Creates PaginatedResponseDto from mapped content and page metadata
     * This is a default method that doesn't use MapStruct's automatic mapping
     * to avoid generic type issues
     */
    default <T> PaginatedResponseDto<T> toPaginatedResponseDto(Page<?> page, List<T> mappedContent) {
        return PaginatedResponseDto.<T>builder()
                .content(mappedContent)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }


    default <T> PaginatedResponseDto<T> createPaginatedResponse(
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