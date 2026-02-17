package isp.lab5.exercise2;

public class SmartWatch implements Chargeable{
    private int batteryLevel;

    public SmartWatch(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void charge(int durationInMinutes) {
        boolean ok = false;
        int minutes=0;
        int battery_charged;
        while (!ok) {
            if (batteryLevel > 100) {
                batteryLevel=100;
                System.out.println("Battery of smartwatch is charged in: " + minutes +" minutes!");
                ok = true;
            } else {
                battery_charged=100-batteryLevel;
                if(battery_charged>durationInMinutes) {
                    batteryLevel +=3* durationInMinutes;
                    minutes+=durationInMinutes;
                }
                else if(battery_charged<durationInMinutes) {
                    batteryLevel+=3*battery_charged;
                    minutes+=battery_charged;
                }

            }
        }

    }
    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }


}
