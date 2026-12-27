package org.example.managementstorage.global;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    // 공통
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "입력값이 올바르지 않습니다."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),

    // 냉장고
    STORAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "회원님의 냉장고가 존재하지 않습니다."),

    // 식품
    FOOD_NOT_FOUND(HttpStatus.NOT_FOUND, "냉장고에 해당 음식이 존재하지 않습니다.");

    private final HttpStatus httpStatus;
    private final String message;
}
