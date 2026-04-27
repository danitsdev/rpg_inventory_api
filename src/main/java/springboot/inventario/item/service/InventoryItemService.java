package springboot.inventario.item.service;

import org.springframework.stereotype.Service;
import springboot.inventario.common.exception.BusinessException;
import springboot.inventario.common.exception.ItemNotFoundException;
import springboot.inventario.item.dto.CreateItemRequest;
import springboot.inventario.item.dto.ItemResponse;
import springboot.inventario.item.dto.UpdateItemRequest;
import springboot.inventario.item.model.InventoryItem;
import springboot.inventario.item.model.ItemType;
import springboot.inventario.item.model.Rarity;
import springboot.inventario.item.repository.InventoryItemRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryItemService {
    private final InventoryItemRepository inventoryItemRepository;

    public InventoryItemService(InventoryItemRepository inventoryItemRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
    }

    public ItemResponse create(CreateItemRequest request) {
        var item = new InventoryItem();

        item.setName(request.name());
        item.setRarity(request.rarity());
        item.setType(request.type());
        item.setQuantity(request.quantity());
        item.setEquipped(false);
        item.setCreatedAt(LocalDateTime.now());
        item.setUpdatedAt(LocalDateTime.now());

        var savedItem = inventoryItemRepository.save(item);
        return savedItem.toResponse();
    }

    public List<ItemResponse> findAll(String name, ItemType type, Rarity rarity, Boolean equipped) {
        return inventoryItemRepository.findByFilters(name, type, rarity, equipped)
                .stream()
                .map(InventoryItem::toResponse)
                .toList();
    }

    public ItemResponse findById(Long id) {
        return findEntityById(id).toResponse();
    }

    public ItemResponse update(Long id, UpdateItemRequest request) {
        var item = findEntityById(id);

        item.setName(request.name());
        item.setType(request.type());
        item.setRarity(request.rarity());
        item.setQuantity(request.quantity());
        item.setUpdatedAt(LocalDateTime.now());

        var savedItem = inventoryItemRepository.save(item);
        return savedItem.toResponse();
    }

    public void equip(Long id) {
        var item = findEntityById(id);

        if (item.getType() != ItemType.WEAPON && item.getType() != ItemType.ARMOR) {
            throw new BusinessException("Only weapons and armor can be equipped");
        }

        item.setEquipped(true);
        item.setUpdatedAt(LocalDateTime.now());

        inventoryItemRepository.save(item);
    }

    public void unequip(Long id) {
        var item = findEntityById(id);

        if (item.getType() != ItemType.WEAPON && item.getType() != ItemType.ARMOR) {
            throw new BusinessException("Only weapons and armor can be unequipped");
        }

        item.setEquipped(false);
        item.setUpdatedAt(LocalDateTime.now());

        inventoryItemRepository.save(item);
    }

    public void consume(Long id, Integer quantity) {
        var item = findEntityById(id);

        if (item.getType() != ItemType.POTION && item.getType() != ItemType.MATERIAL) {
            throw new BusinessException("Only potions and materials can be consumed");
        }

        if (quantity == null || quantity < 1) {
            throw new BusinessException("Quantity must be greater than zero");
        }

        int remaining = item.getQuantity() - quantity;

        if (remaining < 0) {
            throw new BusinessException("Insufficient quantity");
        }

        if (remaining == 0) {
            inventoryItemRepository.delete(item);
            return;
        }

        item.setQuantity(remaining);
        item.setUpdatedAt(LocalDateTime.now());

        inventoryItemRepository.save(item);
    }

    public void delete(Long id) {
        var item = findEntityById(id);
        inventoryItemRepository.delete(item);
    }

    private InventoryItem findEntityById(Long id) {
        return inventoryItemRepository.findById(id).orElseThrow(ItemNotFoundException::new);
    }
}