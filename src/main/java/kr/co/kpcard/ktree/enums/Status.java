package kr.co.kpcard.ktree.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Status {
    NOT_SET(0, "미설정"),
    SELF_SET_COMPLETE(1, "본인설정완료"),
    FIRST_EVAL_COMPLETE(2, "1차평가완료"),
    SECOND_EVAL_COMPLETE(3, "2차평가완료"),
    SELF_SET_COMMENT(4, "본인설정코멘트"),
    FIRST_EVAL_COMMENT(5, "1차평가자코멘트"),
    SECOND_EVAL_COMMENT(6, "2차평가자코멘트");

    private final int code;
    private final String description;

    public static Status fromCode(int code) {
        for (Status status : Status.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status code: " + code);
    }
}
