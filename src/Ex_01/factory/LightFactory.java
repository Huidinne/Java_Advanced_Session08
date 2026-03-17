package Ex_01.factory;

import Ex_01.device.Device;
import Ex_01.device.Light;

public class LightFactory extends DeviceFactory {

    @Override
    public Device createDevice() {
        System.out.println("LightFactory: Đã tạo đèn mới.");
        return new Light();
    }
}
