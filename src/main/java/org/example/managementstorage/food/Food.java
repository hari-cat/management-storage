package org.example.managementstorage.food;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.managementstorage.common.SoftDeleteEntity;
import org.example.managementstorage.storage.Storage;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Food extends SoftDeleteEntity {
    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodCategory category;

    private long quantity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "storage_id", nullable = false)
    private Storage storage;

    private void decrease(long quantity){
        if(this.quantity < 0) {
            throw new IllegalArgumentException("냉장고에 해당 제품이 없습니다.");
        }

        this.quantity += quantity;
    }

    private LocalDateTime expiredAt;
}
