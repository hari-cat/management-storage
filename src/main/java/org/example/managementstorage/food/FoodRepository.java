package org.example.managementstorage.food;

import org.example.managementstorage.storage.Storage;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FoodRepository extends JpaRepository<Food, Long> {
    Slice<Food> findByStorageAndDeletedAtIsNull(Storage storage, Pageable pageable);
    Optional<Food> findByIdAndStorageIdAndDeletedAtIsNull(Long id, Long storageId);
}
