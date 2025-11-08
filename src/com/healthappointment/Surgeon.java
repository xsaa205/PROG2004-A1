package com.healthappointment;

public class Surgeon extends HealthProfessional {
    // 外科医生特有实例变量：手术室编号（区分全科医生）
    private String operatingRoomNumber;

    // 1. 默认构造方法（作业要求，通过初始化逻辑+静态方法调用消除警告）
    public Surgeon() {
        super(); // 调用父类默认构造，初始化父类属性
        setOperatingRoomNumber("OR-Default"); // 调用Setter设置默认手术室编号
        System.out.println("[Default Surgeon] Created with operating room: " + getOperatingRoomNumber());
    }

    // 2. 全参构造方法（含父类所有变量，作业要求，调用Setter消除警告）
    public Surgeon(int id, String name, String workLocation, String operatingRoomNumber) {
        super(id, name, workLocation); // 调用父类全参构造
        setOperatingRoomNumber(operatingRoomNumber); // 调用Setter替代直接赋值，触发使用
    }

    // 3. 重写打印方法（调用Getter消除警告，含职业类型标注）
    @Override
    public void printDetails() {
        System.out.println("=== Surgeon Details ===");
        super.printDetails(); // 调用父类打印方法
        // 调用getOperatingRoomNumber()替代直接访问属性，消除未使用警告
        System.out.println("Operating Room Number: " + getOperatingRoomNumber());
        System.out.println("Professional Type: Surgeon"); // 明确标注职业类型
        System.out.println(); // 换行提升可读性
    }

    // Getter（被printDetails()调用，无警告）
    public String getOperatingRoomNumber() {
        return operatingRoomNumber;
    }

    // Setter（被两个构造方法调用，消除未使用警告，添加数据验证）
    public void setOperatingRoomNumber(String operatingRoomNumber) {
        // 验证手术室编号格式（需以"OR-"开头，符合医院编号规范）
        if (operatingRoomNumber != null && operatingRoomNumber.startsWith("OR-")) {
            this.operatingRoomNumber = operatingRoomNumber;
        } else {
            System.out.println("Warning: Invalid operating room format (must start with 'OR-'). Using default 'OR-Default'.");
            this.operatingRoomNumber = "OR-Default"; // 赋值默认值，避免无效数据
        }
    }

    // 新增：静态工厂方法（用于主动调用默认构造，需在主类中调用以消除警告）
    public static Surgeon createDefaultSurgeon() {
        return new Surgeon(); // 直接调用默认构造
    }
}