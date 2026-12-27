package org.example.managementstorage.storage;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.example.managementstorage.global.SoftDeleteEntity;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Storage extends SoftDeleteEntity {
    private String name;
}
