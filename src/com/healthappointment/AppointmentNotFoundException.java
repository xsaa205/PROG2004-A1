package com.healthappointment;

/**
 * 自定义运行时异常：用于标识取消预约时，未找到对应手机号的预约
 */
public class AppointmentNotFoundException extends RuntimeException {
    public AppointmentNotFoundException(String message) {
        super(message);
    }
}