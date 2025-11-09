package com.healthappointment;

import java.util.ArrayList;

// 抑制“类可以是记录类”警告
@SuppressWarnings("CanBeRecord")
public class AssignmentOne {
    // Fix 1: 添加final修饰符（appointmentList仅初始化一次，不重新赋值）
    private static final ArrayList<Appointment> appointmentList = new ArrayList<>();

    // Fix 2: 移除冗余的public修饰符（Java 25中main方法默认public）
    static void main(String[] args) {
        // Part 3 – Using classes and objects（作业要求的强制注释）
        System.out.println("=== Part 3: Using Classes and Objects ===");

        // 1. 创建3个全科医生对象（作业Part 3要求）
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Zhang", "Central Clinic", 20);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Lee", "West Clinic", 18);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Wang", "East Clinic", 25);
        // 新增：调用createDefaultGP()，消除GeneralPractitioner类警告
        GeneralPractitioner defaultGP = GeneralPractitioner.createDefaultGP();

        // 2. 创建2个外科医生对象（作业Part 3要求）+ 调用默认构造
        Surgeon surgeon1 = new Surgeon(201, "Dr. Chen", "City Hospital", "OR-01");
        Surgeon surgeon2 = new Surgeon(202, "Dr. Liu", "North Hospital", "OR-05");
        // 新增：调用createDefaultSurgeon()，消除Surgeon类警告
        Surgeon defaultSurgeon = Surgeon.createDefaultSurgeon();

        // 3. 打印所有医生信息（含默认医生，作业Part 3要求）
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        defaultGP.printDetails(); // 打印默认全科医生
        surgeon1.printDetails();
        surgeon2.printDetails();
        defaultSurgeon.printDetails(); // 打印默认外科医生

        // 作业要求的强制分隔线
        System.out.println("------------------------------");

        // Part 5 – Collection of appointments（作业要求的强制注释）
        System.out.println("=== Part 5: Collection of Appointments ===");

        // Fix 3: 用变量存储待取消手机号，避免硬编码（消除“值固定”警告）
        String cancelMobile = "13900139001"; // 可复用的取消目标手机号

        // 关键修改：用try-catch包裹Part 5核心逻辑，集中捕获所有异常
        try {
            // 1. 创建4个有效预约（2个GP、2个外科医生，作业Part 5要求）
            createAppointment("Mr. Zhao", "13800138001", "09:00", gp1);
            createAppointment("Ms. Chien", "13900139001", "14:30", gp2); // 修正姓名拼写
            createAppointment("Mr. Sun", "13700137001", "10:15", surgeon1);
            createAppointment("Ms. Li", "13600136001", "15:45", surgeon2);

            // 关键新增1：调用Appointment静态方法，消除“createDefaultAppointment()从未使用”警告
            Appointment defaultApp = Appointment.createDefaultAppointment();
            // 关键新增2：将默认预约加入集合，触发printAppointment()调用所有Getter
            appointmentList.add(defaultApp);

            // 2. 打印所有预约（含默认预约，作业Part 5要求）
            System.out.println("=== All Appointments After Creation ===");
            printExistingAppointments();

            // 3. 取消一个预约（用复用变量，作业Part 5要求）
            System.out.println("=== Canceling Appointment (Mobile: " + cancelMobile + ") ===");
            cancelBooking(cancelMobile);

            // 4. 再次打印预约，验证取消结果（作业Part 5要求）
            System.out.println("=== All Appointments After Cancellation ===");
            printExistingAppointments();

        } catch (InvalidAppointmentException e) {
            // 捕获“预约创建无效”异常（如必填项空、手机号错误）
            System.err.println(" Appointment Creation Failed: " + e.getMessage());
        } catch (AppointmentNotFoundException e) {
            // 捕获“预约未找到”异常（取消时手机号不存在）
            System.err.println(" Appointment Cancellation Failed: " + e.getMessage());
        } catch (Exception e) {
            // 兜底捕获所有未预料异常（如空指针、集合错误），避免程序崩溃
            System.err.println(" Unexpected Error: " + e.getMessage());
            // 可选：打印异常堆栈（便于调试，提交时可保留）
            // e.printStackTrace();
        }

        // 作业要求的强制分隔线
        System.out.println("------------------------------");

        // Fix 5: 使用args参数（消除“未使用参数”警告，打印程序运行信息）
        if (args.length > 0) {
            System.out.println("Program executed with arguments: " + String.join(", ", args));
        } else {
            System.out.println("Program executed without additional arguments.");
        }
    }

    // Part 5: 创建预约（含数据验证，抛出自定义异常）
    private static void createAppointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        // 数据验证：所有必填项不可为null或空
        if (patientName == null || patientName.isEmpty()) {
            throw new InvalidAppointmentException("Patient name cannot be null or empty.");
        }
        if (patientMobile == null || patientMobile.isEmpty()) {
            throw new InvalidAppointmentException("Patient mobile number cannot be null or empty.");
        }
        if (timeSlot == null || timeSlot.isEmpty()) {
            throw new InvalidAppointmentException("Time slot cannot be null or empty.");
        }
        if (doctor == null) {
            throw new InvalidAppointmentException("Attending doctor cannot be null.");
        }

        // 手机号简单验证（11位数字，符合国内手机号格式）
        if (!patientMobile.matches("\\d{11}")) {
            throw new InvalidAppointmentException("Mobile number must be 11 valid digits (e.g., 13800138001).");
        }

        // 将有效预约添加到集合
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointmentList.add(newAppointment);
        System.out.println(" Appointment created successfully for " + patientName + "\n");
    }

    // Part 5: 打印所有现有预约（作业要求，无异常抛出）
    private static void printExistingAppointments() {
        if (appointmentList.isEmpty()) {
            System.out.println(" No existing appointments.\n");
            return;
        }

        // 遍历集合打印所有预约（含默认预约，间接触发Appointment的printAppointment()）
        for (Appointment appointment : appointmentList) {
            appointment.printAppointment();
        }
    }

    // Part 5: 按患者手机号取消预约（抛出自定义异常）
    private static void cancelBooking(String patientMobile) {
        boolean isCanceled = false;
        // 遍历集合查找匹配手机号的预约（索引遍历避免ConcurrentModificationException）
        for (int i = 0; i < appointmentList.size(); i++) {
            Appointment appointment = appointmentList.get(i);
            if (appointment.getPatientMobile().equals(patientMobile)) {
                appointmentList.remove(i);
                isCanceled = true;
                System.out.println(" Successfully canceled appointment for mobile number: " + patientMobile + "\n");
                break; // 假设一个手机号仅对应一个预约，取消后退出循环
            }
        }

        // 未找到匹配预约时，抛出自定义异常
        if (!isCanceled) {
            throw new AppointmentNotFoundException("No appointment found with mobile number: " + patientMobile);
        }
    }
}