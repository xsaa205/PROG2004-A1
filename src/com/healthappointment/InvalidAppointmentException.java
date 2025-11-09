package com.healthappointment;

/**
 * 自定义运行时异常：用于标识预约创建过程中的无效数据（如必填项为空、手机号格式错误）
 */
public class InvalidAppointmentException extends RuntimeException {
    // 构造方法：接收异常提示信息
    public InvalidAppointmentException(String message) {
        super(message);
    }
}