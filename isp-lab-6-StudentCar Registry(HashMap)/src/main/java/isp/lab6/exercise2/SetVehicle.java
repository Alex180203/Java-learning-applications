package isp.lab6.exercise2;

import java.util.Objects;

public class SetVehicle {
    private String VIN;
    private String licence_plate;
    private String fabricant;
    private String model;
    private int yr;

    public SetVehicle(String VIN, String licence_plate, String fabricant, String model, int yr) {
        this.VIN = VIN;
        this.licence_plate = licence_plate;
        this.fabricant = fabricant;
        this.model = model;
        this.yr = yr;
    }

    public String getVIN() {
        return VIN;
    }

    public void setVIN(String VIN) {
        this.VIN = VIN;
    }

    public String getLicence_plate() {
        return licence_plate;
    }

    public void setLicence_plate(String licence_plate) {
        this.licence_plate = licence_plate;
    }

    public String getFabricant() {
        return fabricant;
    }

    public void setFabricant(String fabricant) {
        this.fabricant = fabricant;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYr() {
        return yr;
    }

    public void setYr(int yr) {
        this.yr = yr;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SetVehicle that = (SetVehicle) o;
        return Objects.equals(VIN, that.VIN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(VIN);
    }

    @Override
    public String toString() {
        return "SetVehicle{" +
                "VIN='" + VIN + '\'' +
                ", licence_plate='" + licence_plate + '\'' +
                ", fabricant='" + fabricant + '\'' +
                ", model='" + model + '\'' +
                ", yr=" + yr +
                '}';
    }
}
