package aut.isp.lab4.exercise1;

public class AquariumController {
    private String manufacturer;
    private String model;
    private float currentTime_h;
    private float currentTime_min;

    public AquariumController(String manufacturer, String model) {
        this.manufacturer = manufacturer;

        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setCurrentTime_h(float currentTime_h) {
        this.currentTime_h = currentTime_h;
    }
    public float getCurrentTime_h() {
        return currentTime_h;
    }
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }


    public void setCurrentTime_min(float currentTime_min) {
        this.currentTime_min = currentTime_min;
    }

    public float getCurrentTime_min() {
        return currentTime_min;
    }
    public void setCurrentTime(float currentTime_h,float currentTime_min) {
        boolean ok = true;

        if (currentTime_h >= 0 && currentTime_h <= 23) {
            this.currentTime_h = currentTime_h;
        } else {
            ok = false;
        }
        if (currentTime_min >= 0 && currentTime_min <= 59) {
            this.currentTime_min = currentTime_min;
        } else {
            ok = false;
        }
        if (!ok) {
            System.out.println("Modify the hour or minute!!");
            return;
        }
    }
    @Override
    public String toString() {
        return "AquariumController{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", currentTime_h=" + currentTime_h +
                ", currentTime_min=" + currentTime_min +
                '}';
    }
}


