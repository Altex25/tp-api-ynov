package fr.ynov.catalogue.dto;

import org.springframework.data.domain.Page;

import java.util.List;

/** Reponse paginee stable, independante de la serialisation interne de Spring Data. */
public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages) {

    public static <T> PageResponse<T> of(Page<T> page) {
        return new PageResponse<>(page.getContent(), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
