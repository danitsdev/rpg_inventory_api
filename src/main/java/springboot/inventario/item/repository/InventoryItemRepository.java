package springboot.inventario.item.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import springboot.inventario.item.model.InventoryItem;
import springboot.inventario.item.model.ItemType;
import springboot.inventario.item.model.Rarity;

import java.util.List;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    @Query("SELECT i FROM InventoryItem i WHERE " +
            "(:name IS NULL OR LOWER(i.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:type IS NULL OR i.type = :type) AND " +
            "(:rarity IS NULL OR i.rarity = :rarity) AND " +
            "(:equipped IS NULL OR i.equipped = :equipped)")
    List<InventoryItem> findByFilters(
            @Param("name") String name,
            @Param("type") ItemType type,
            @Param("rarity") Rarity rarity,
            @Param("equipped") Boolean equipped
    );
}
