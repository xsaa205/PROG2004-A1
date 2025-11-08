package com.healthappointment;

public class GeneralPractitioner extends HealthProfessional {
    private int maxPatientsPerDay; // 全科医生特有属性：每日最大接诊数

    // 1. 默认构造方法（作业要求，含初始化逻辑）
    public GeneralPractitioner() {
        super();
        setMaxPatientsPerDay(15);
        System.out.println("[Default GP] Created with max daily patients: " + getMaxPatientsPerDay());
    }

    // 2. 全参构造方法（作业要求，调用Setter验证数据）
    public GeneralPractitioner(int id, String name, String workLocation, int maxPatientsPerDay) {
        super(id, name, workLocation);
        setMaxPatientsPerDay(maxPatientsPerDay);
    }

    // 3. 重写打印方法（调用Getter，消除警告）
    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner Details ===");
        super.printDetails();
        System.out.println("Max Patients Per Day: " + getMaxPatientsPerDay());
        System.out.println("Professional Type: General Practitioner\n");
    }

    // Getter（被printDetails()调用）
    public int getMaxPatientsPerDay() {
        return maxPatientsPerDay;
    }

    // Setter（被两个构造方法调用，含数据验证）
    public void setMaxPatientsPerDay(int maxPatientsPerDay) {
        if (maxPatientsPerDay > 0 && maxPatientsPerDay <= 30) {
            this.maxPatientsPerDay = maxPatientsPerDay;
        } else {
            System.out.println("Warning: Max patients must be 1-30. Using default 15.");
            this.maxPatientsPerDay = 15;
        }
    }

    // 静态工厂方法（用于创建默认全科医生，需在主类中调用）
    public static GeneralPractitioner createDefaultGP() {
        return new GeneralPractitioner(); // 调用默认构造
    }
}