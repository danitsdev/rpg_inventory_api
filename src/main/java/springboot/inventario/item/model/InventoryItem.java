package springboot.inventario.item.model;

import jakarta.persistence.*;
import springboot.inventario.item.dto.ItemResponse;

import java.time.LocalDateTime;

@Entity
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private ItemType type;

    @Enumerated(EnumType.STRING)
    private Rarity rarity;

    private Integer quantity;
    private Boolean equipped;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public InventoryItem () {

    }

    public InventoryItem(String name, ItemType type, Rarity rarity, Integer quantity) {
        this.name = name;
        this.type = type;
        this.rarity = rarity;
        this.quantity = quantity;
        this.equipped = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ItemType getType() {
        return type;
    }

    public void setType(ItemType type) {
        this.type = type;
    }

    public Rarity getRarity() {
        return rarity;
    }

    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Boolean getEquipped() {
        return equipped;
    }

    public void setEquipped(Boolean equipped) {
        this.equipped = equipped;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ItemResponse toResponse() {
        return new ItemResponse(id, name, type, rarity, quantity, equipped, createdAt, updatedAt);
    }
}