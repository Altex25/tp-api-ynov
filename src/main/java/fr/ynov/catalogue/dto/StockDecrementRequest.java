package fr.ynov.catalogue.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record StockDecrementRequest(@NotNull @Min(1) Integer quantite) {
}
