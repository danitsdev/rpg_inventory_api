package springboot.inventario.item.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import springboot.inventario.item.model.ItemType;
import springboot.inventario.item.model.Rarity;

public record CreateItemRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 3, message = "Name must have at least 3 characters")
        String name,

        @NotNull(message = "Type is required")
        ItemType type,

        @NotNull(message = "Rarity is required")
        Rarity rarity,

        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be at least 1")
        Integer quantity
) {
}