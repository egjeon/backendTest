package me.eungwang.backendtest.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

/**
 * 공통 API 응답 래퍼
 *
 * 모든 API는 이 형태로 응답을 내려줌:
 * {
 *   "code"    : 200,
 *   "message" : "OK",
 *   "data"    : { ... }   // 데이터 없으면 null (직렬화 제외)
 * }
 *
 * 사용법:
 *   - 성공: ApiResponse.ok(data)
 *   - 성공 (메시지 커스텀): ApiResponse.ok("등록 완료", data)
 *   - 실패: ApiResponse.error(400, "잘못된 요청")
 */
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL) // null 필드는 JSON에서 제외
public class ApiResponse<T> {

    private final int code;       // HTTP 상태 코드
    private final String message; // 응답 메시지
    private final T data;         // 실제 데이터 (제네릭)

    private ApiResponse(int code, String message, T data) {
        this.code    = code;
        this.message = message;
        this.data    = data;
    }

    // -------------------------------------------------------
    // 성공 응답 (200)
    // -------------------------------------------------------

    /** 데이터만 있을 때 */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, "OK", data);
    }

    /** 메시지를 직접 지정하고 싶을 때 (ex. "등록 완료") */
    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(200, message, data);
    }

    /** 데이터 없이 메시지만 (ex. 삭제 성공) */
    public static <T> ApiResponse<T> ok(String message) {
        return new ApiResponse<>(200, message, null);
    }

    // -------------------------------------------------------
    // 실패 응답
    // -------------------------------------------------------

    /** 에러 코드 + 메시지 */
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}
