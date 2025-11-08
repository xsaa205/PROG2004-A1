package com.healthappointment;

public class Appointment {
    // 添加final修饰符（消除“字段可能为final”提示，预约创建后信息不可修改）
    private final String patientName;
    private final String patientMobile;
    private final String timeSlot;
    private final HealthProfessional doctor;

    // 1. 默认构造方法（作业要求，初始化final字段，避免null）
    public Appointment() {
        this.patientName = "Unnamed Patient";
        this.patientMobile = "Unregistered";
        this.timeSlot = "Not Scheduled";
        this.doctor = new HealthProfessional(0, "Default Doctor", "Default Clinic");
        System.out.println("[Default Appointment] Created (use parameterized constructor for valid bookings)");
    }

    // 2. 全参构造方法（初始化所有final字段，作业要求）
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.doctor = doctor;
    }

    // 3. 打印所有字段（调用所有Getter，消除Getter未使用警告）
    public void printAppointment() {
        System.out.println("=== Appointment Details ===");
        System.out.println("Patient Name: " + getPatientName()); // 调用getPatientName()
        System.out.println("Patient Mobile: " + getPatientMobile());
        System.out.println("Time Slot: " + getTimeSlot()); // 调用getTimeSlot()
        System.out.println("Attending Doctor: " + getDoctor().getName()); // 调用getDoctor()
        System.out.println("Doctor ID: " + getDoctor().getId());
        System.out.println("Doctor's Work Location: " + getDoctor().getWorkLocation()); // 联动父类方法
        System.out.println(); // 换行提升可读性
    }

    // Getter（final字段仅需Getter，无Setter，符合封装原则）
    public String getPatientMobile() {
        return patientMobile;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public HealthProfessional getDoctor() {
        return doctor;
    }

    // 静态工厂方法（主类调用以触发默认构造，消除“默认构造未使用”警告）
    public static Appointment createDefaultAppointment() {
        return new Appointment();
    }
}