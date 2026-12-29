package org.example.managementstorage.food;

import org.example.managementstorage.global.BusinessException;
import org.example.managementstorage.global.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
class FoodServiceTest {

    @Mock
    private FoodRepository foodRepository;

    @InjectMocks
    private FoodService foodService;

    @Test
    @DisplayName("로그인한 사용자의 냉장고의 음식물이 아니면 예외가 발생한다.")
    void getProduct_foodNotFound_throwsException() {
        foodRepository.saveAll(List.of(new Food()));

        assertThatThrownBy(() -> foodService.getProduct(1L))
                .isInstanceOfSatisfying(BusinessException.class, e -> assertThat(e.getErrorCode()).isEqualTo(ErrorCode.FOOD_NOT_FOUND));
    }
}