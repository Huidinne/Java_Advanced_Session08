package Ex_01;

import Ex_01.connection.HardwareConnection;
import Ex_01.device.Device;
import Ex_01.factory.*;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static List<Device> devices = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    HardwareConnection.getInstance();
                    break;

                case 2:
                    createDevice();
                    break;

                case 3:
                    turnOnDevice();
                    break;

                case 4:
                    turnOffDevice();
                    break;

                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
            }
        }
    }

    static void createDevice() {

        System.out.println("1. Đèn");
        System.out.println("2. Quạt");
        System.out.println("3. Điều hòa");

        System.out.print("Chọn: ");
        int type = Integer.parseInt(sc.nextLine());

        DeviceFactory factory = null;

        switch (type) {
            case 1:
                factory = new LightFactory();
                break;
            case 2:
                factory = new FanFactory();
                break;
            case 3:
                factory = new AirConditionerFactory();
                break;
        }

        if (factory != null) {
            Device device = factory.createDevice();
            devices.add(device);
        }
    }

    static void turnOnDevice() {

        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị.");
            return;
        }

        System.out.print("Chọn thiết bị: ");
        int index = Integer.parseInt(sc.nextLine());

        devices.get(index - 1).turnOn();
    }

    static void turnOffDevice() {

        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị.");
            return;
        }

        System.out.print("Chọn thiết bị: ");
        int index = Integer.parseInt(sc.nextLine());

        devices.get(index - 1).turnOff();
    }
}
