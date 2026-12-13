//вторая сторона моста, выражает действия девайса
public class RemoteControl {
    protected final Device device;

    public RemoteControl(Device device) {
        this.device = device;
    }

    public void togglePower() {
        if (device.isEnabled()) {
            device.disable();
        } else {
            device.enable();
        }
    }

    public void volumeUp() {
        if (device.isEnabled()) {
            device.setVolume(device.getVolume() + 5);
        }
    }

    public void volumeDown() {
        if (device.isEnabled()) {
            device.setVolume(device.getVolume() - 5);
        }
    }

    public String status() {
        return device.getName() + ": " + (device.isEnabled() ? "включён" : "выключен")
                + ", громкость " + device.getVolume();
    }
}
class AdvancedRemote extends RemoteControl {
    AdvancedRemote(Device device) {
        super(device);
    }

    void mute() {
        if (device.isEnabled()) {
            device.setVolume(0);
        }
    }
}