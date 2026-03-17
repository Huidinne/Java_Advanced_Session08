package Ex_01.factory;

import Ex_01.device.Device;
import Ex_01.device.AirConditioner;

public class AirConditionerFactory extends DeviceFactory {

    @Override
    public Device createDevice() {
        System.out.println("AirConditionerFactory: Đã tạo điều hòa mới.");
        return new AirConditioner();
    }
}
