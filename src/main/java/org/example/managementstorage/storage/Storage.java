package org.example.managementstorage.storage;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.example.managementstorage.common.SoftDeleteEntity;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Storage extends SoftDeleteEntity {
    private String name;
}
