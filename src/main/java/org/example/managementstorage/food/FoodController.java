package org.example.managementstorage.food;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.managementstorage.food.dto.FoodResponse;
import org.example.managementstorage.global.dto.SliceResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @GetMapping
    public SliceResponse<FoodResponse> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("page ={}, size ={}", page, size);
        return foodService.getProducts(pageable);
    }

    @GetMapping("/{id}")
    public FoodResponse getProduct(@PathVariable(name = "id") Long id) {
        return foodService.getProduct(id);
    }
}
