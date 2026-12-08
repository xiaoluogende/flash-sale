package com.flashsale.common.result;

import lombok.Getter;

@Getter
public enum ResultCode {
    SUCCESS(200,"成功"),

    PARAM_ERROR(400,"参数错误"),
    UNAUTHORIZED(401,"未登录或登录已过期"),
    FORBIDDEN(403,"无权限访问"),
    NOT_FOUND(404,"资源不存在"),
    SYSTEM_ERROR(500,"系统繁忙，请稍后重试"),

    STOCK_EMPTY(1001,"商品已售罄"),
    ACTIVITY_NOT_START(1002,"活动尚未开始"),
    ACTIVITY_ENDED(1003,"活动已经结束"),
    REPEAT_ORDER(1004,"您已经参加过本轮秒杀"),
    TOO_MANY_REQUESTS(1005,"请求过于繁忙，请稍后再试"),
    ORDER_NOT_FOUND(1006,"订单不存在"),
    PAY_TIMEOUT(1007,"支付超时，订单已取消");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

}
