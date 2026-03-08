package com.etc.daily.common;

import lombok.Getter;

@Getter
public enum ResultCode {
    SUCCESS(200, "操作成功"),
    ERROR(500, "操作失败"),
    
    // 认证相关
    UNAUTHORIZED(401, "未授权，请先登录"),
    FORBIDDEN(403, "无权限访问"),
    TOKEN_EXPIRED(401001, "Token已过期"),
    TOKEN_INVALID(401002, "Token无效"),
    
    // 参数相关
    PARAM_ERROR(400001, "参数错误"),
    PARAM_MISSING(400002, "缺少必要参数"),
    PARAM_TYPE_ERROR(400003, "参数类型错误"),
    
    // 用户相关
    USER_NOT_FOUND(404001, "用户不存在"),
    USER_ALREADY_EXISTS(409001, "用户已存在"),
    USERNAME_OR_PASSWORD_ERROR(400101, "用户名或密码错误"),
    USER_DISABLED(400102, "用户已被禁用"),
    OLD_PASSWORD_ERROR(400103, "原密码错误"),
    
    // 日报相关
    REPORT_NOT_FOUND(404101, "日报不存在"),
    REPORT_ALREADY_EXISTS(409101, "该日期日报已存在"),
    REPORT_CANNOT_EDIT(400201, "日报状态不允许编辑"),
    REPORT_CANNOT_AUDIT(400202, "日报状态不允许审核"),
    
    // 客服中心相关
    CENTER_NOT_FOUND(404201, "客服中心不存在"),
    CENTER_ALREADY_EXISTS(409201, "客服中心已存在"),
    
    // 系统相关
    SYSTEM_ERROR(500001, "系统内部错误"),
    DATABASE_ERROR(500002, "数据库操作失败"),
    FILE_UPLOAD_ERROR(500003, "文件上传失败"),
    FILE_DOWNLOAD_ERROR(500004, "文件下载失败");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
