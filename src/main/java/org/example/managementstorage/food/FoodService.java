package org.example.managementstorage.food;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.managementstorage.dto.SliceResponse;
import org.example.managementstorage.food.dto.FoodResponse;
import org.example.managementstorage.storage.Storage;
import org.example.managementstorage.storage.StorageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodRepository foodRepository;

    private final StorageRepository storageRepository;

    @Transactional(readOnly = false)
    public SliceResponse<FoodResponse> getProducts(Pageable pageable){
        Storage storage = storageRepository.getReferenceById(1L);
        return SliceResponse.from(foodRepository.findByStorageAndDeletedAtIsNull(storage, pageable).map(FoodResponse::from));
    }

}
