package Ex_03;

import Ex_03.device.*;
import Ex_03.command.*;
import Ex_03.remote.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Gán command");
            System.out.println("2. Nhấn nút");
            System.out.println("3. Undo");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Chọn nút: ");
                    int button = Integer.parseInt(sc.nextLine());

                    System.out.println("1. Bật đèn");
                    System.out.println("2. Tắt đèn");
                    System.out.println("3. Bật quạt");
                    System.out.println("4. Tắt quạt");
                    System.out.println("5. Set điều hòa");

                    int cmd = Integer.parseInt(sc.nextLine());

                    Command command = null;

                    switch (cmd) {
                        case 1:
                            command = new LightOnCommand(light);
                            break;
                        case 2:
                            command = new LightOffCommand(light);
                            break;
                        case 3:
                            command = new FanOnCommand(fan);
                            break;
                        case 4:
                            command = new FanOffCommand(fan);
                            break;
                        case 5:
                            System.out.print("Nhập nhiệt độ: ");
                            int temp = Integer.parseInt(sc.nextLine());
                            command = new ACSetTemperatureCommand(ac, temp);
                            break;
                    }

                    remote.setCommand(button, command);
                    break;

                case 2:

                    System.out.print("Nhấn nút: ");
                    int press = Integer.parseInt(sc.nextLine());
                    remote.pressButton(press);
                    break;

                case 3:

                    remote.undo();
                    break;

                case 0:
                    return;
            }
        }
    }
}
