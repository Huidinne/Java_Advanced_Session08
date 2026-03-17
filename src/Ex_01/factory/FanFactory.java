package Ex_01.factory;

import Ex_01.device.Device;
import Ex_01.device.Fan;

public class FanFactory extends DeviceFactory {

    @Override
    public Device createDevice() {
        System.out.println("FanFactory: Đã tạo quạt mới.");
        return new Fan();
    }
}
