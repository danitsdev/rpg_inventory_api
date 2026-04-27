package springboot.inventario.item.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import springboot.inventario.item.dto.CreateItemRequest;
import springboot.inventario.item.dto.ItemResponse;
import springboot.inventario.item.dto.UpdateItemRequest;
import springboot.inventario.item.model.ItemType;
import springboot.inventario.item.model.Rarity;
import springboot.inventario.item.service.InventoryItemService;

import java.util.List;

@RestController
@RequestMapping("/items")
public class InventoryItemController {
    private final InventoryItemService inventoryItemService;

    public InventoryItemController(InventoryItemService inventoryItemService) {
        this.inventoryItemService = inventoryItemService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ItemResponse> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) ItemType type,
            @RequestParam(required = false) Rarity rarity,
            @RequestParam(required = false) Boolean equipped
    ) {
        return inventoryItemService.findAll(name, type, rarity, equipped);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ItemResponse findById(@PathVariable Long id) {
        return inventoryItemService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponse create(@RequestBody @Valid CreateItemRequest request) {
        return inventoryItemService.create(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ItemResponse update(@PathVariable Long id, @RequestBody @Valid UpdateItemRequest request) {
        return inventoryItemService.update(id, request);
    }

    @PatchMapping("/{id}/equip")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void equip(@PathVariable Long id) {
        inventoryItemService.equip(id);
    }

    @PatchMapping("/{id}/unequip")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unequip(@PathVariable Long id) {
        inventoryItemService.unequip(id);
    }

    @PatchMapping("/{id}/consume")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void consume(@PathVariable Long id, @RequestParam("quantity") Integer quantity) {
        inventoryItemService.consume(id, quantity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        inventoryItemService.delete(id);
    }
}