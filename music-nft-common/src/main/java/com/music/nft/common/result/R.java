package com.music.nft.common.result;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 全局统一响应体
 * @param <T> 响应数据类型*/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class R<T> {
    // 状态码：200=成功，400=参数错误，401=未登录，500=服务器异常
    private Integer code;// 响应消息（成功/失败描述）private String msg;// 响应数据（成功时返回，失败时可为 null）private T data;

    public R(int i, String 操作成功, Object o) {
    }

    // 成功响应（无数据）
    public static <T> R<T> success() {
        return new R<>(200, "操作成功", null);}
    // 成功响应（有数据）
    public static <T> R<T> success(T data) {
        return new R<>(200, "操作成功", data);}
    // 失败响应（自定义消息）
    public static <T> R<T> fail(String msg) {return new R<>(500, msg, null);}
    // 失败响应（自定义状态码+消息）
    public static <T> R<T> fail(Integer code, String msg) {return new R<>(code, msg, null);}
}
