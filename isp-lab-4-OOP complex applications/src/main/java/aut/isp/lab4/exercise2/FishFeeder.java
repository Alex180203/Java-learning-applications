package aut.isp.lab4.exercise2;

public class FishFeeder {
    private String manufacturer;
    private String model;
    private int meals;

    public FishFeeder(String manufacturer,String model,int meals){
        this.manufacturer=manufacturer;
        this.model=model;
        this.meals=meals;
    }
    public void feed(){
        if(this.meals!=0) {
            this.meals -= 1;
            System.out.println("The number of meals left is: " + this.meals);
        }
        else{
            System.out.println("There isn't any meal!");
        }
    }
    public void fillUp(){
        this.meals=14;
    }
public void Display(){
    System.out.println(this.meals);
}
    @Override
    public String toString() {
        return "FishFeeder{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", meals=" + meals +
                '}';
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMeals() {
        return meals;
    }

    public void setMeals(int meals) {
        this.meals = meals;
    }
}
