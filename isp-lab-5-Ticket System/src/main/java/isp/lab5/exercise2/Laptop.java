package isp.lab5.exercise2;

public class Laptop implements Chargeable {
    private int batteryLevel;

    public Laptop(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void charge(int durationInMinutes) {
        boolean ok = false;
        int minutes=0;
        int battery_charged;
        while (!ok) {
            if (batteryLevel >= 100) {
                batteryLevel = 100;
                System.out.println("Battery of laptop is charged in: " + minutes + " minutes!");
                ok = true;
            }
            else {
                battery_charged = 100 - batteryLevel;
                if (battery_charged >= durationInMinutes) {
                    batteryLevel += durationInMinutes;
                    minutes += durationInMinutes;
                } else {
                    batteryLevel += battery_charged;
                    minutes += battery_charged;
                }
            }
        }

    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }
}
