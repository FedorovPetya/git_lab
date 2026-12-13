// Реализация (одна сторона моста)
public interface Device {
    String getName();

    boolean isEnabled();

    void enable();

    void disable();

    int getVolume();

    void setVolume(int volume);
}

class Tv implements Device {
    private boolean enabled;
    private int volume = 30;

    @Override
    public String getName() {
        return "Телевизор";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void enable() {
        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
    }
}
class Radio implements Device {
    private boolean enabled;
    private int volume = 5;

    @Override
    public String getName() {
        return "Радио";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void enable() {
        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(10, volume));
    }
}