package org.example.managementstorage.food;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.managementstorage.food.dto.FoodResponse;
import org.example.managementstorage.global.BusinessException;
import org.example.managementstorage.global.ErrorCode;
import org.example.managementstorage.global.dto.SliceResponse;
import org.example.managementstorage.storage.StorageRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FoodService {

    // TODO 로그인 기능 구현 후, 로그인한 사용자의 냉장고 ID로 대체할 것
    private static final Long CURRENT_STORAGE_ID = 1L;

    private final FoodRepository foodRepository;

    private final StorageRepository storageRepository;

    public SliceResponse<FoodResponse> getProducts(Pageable pageable) {
        validateStorageExists(CURRENT_STORAGE_ID);
        return SliceResponse.from(
                foodRepository.findByStorageIdAndDeletedAtIsNull(CURRENT_STORAGE_ID, pageable)
                        .map(FoodResponse::from));
    }

    public FoodResponse getProduct(Long id) {
        validateStorageExists(CURRENT_STORAGE_ID);
        return foodRepository.findByIdAndStorageIdAndDeletedAtIsNull(id, CURRENT_STORAGE_ID)
                .map(FoodResponse::from)
                .orElseThrow(() -> new BusinessException(ErrorCode.FOOD_NOT_FOUND));
    }

    private void validateStorageExists(Long storageId) {
        if (!storageRepository.existsById(storageId)) {
            throw new BusinessException(ErrorCode.STORAGE_NOT_FOUND);
        }
    }
}
