package springboot.inventario.item.dto;

import springboot.inventario.item.model.ItemType;
import springboot.inventario.item.model.Rarity;

import java.time.LocalDateTime;

public record ItemResponse (
        Long id,
        String name,
        ItemType type,
        Rarity rarity,
        Integer quantity,
        Boolean equipped,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
){}
