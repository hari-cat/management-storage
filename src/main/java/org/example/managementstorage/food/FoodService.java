package org.example.managementstorage.food;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.managementstorage.global.dto.SliceResponse;
import org.example.managementstorage.food.dto.FoodResponse;
import org.example.managementstorage.global.BusinessException;
import org.example.managementstorage.global.ErrorCode;
import org.example.managementstorage.storage.Storage;
import org.example.managementstorage.storage.StorageRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodRepository foodRepository;

    private final StorageRepository storageRepository;

    @Transactional(readOnly = true)
    public SliceResponse<FoodResponse> getProducts(Pageable pageable) {
        // TODO 로그인한 본인의 냉장고인지 확인하는 로직 공통으로 추출할 것
        Storage storage = storageRepository.findById(1L).orElseThrow(() -> new BusinessException(ErrorCode.STORAGE_NOT_FOUND));
        return SliceResponse.from(foodRepository.findByStorageAndDeletedAtIsNull(storage, pageable).map(FoodResponse::from));
    }

    @Transactional(readOnly = true)
    public FoodResponse getProduct(Long id) {
        // TODO 로그인한 본인의 냉장고인지 확인하는 로직 공통으로 추출할 것
        Food food = foodRepository.findByIdAndDeletedAtIsNull(id).orElseThrow(() -> new BusinessException(ErrorCode.FOOD_NOT_FOUND));
        return FoodResponse.from(food);
    }
}
