package aut.isp.lab4.exercise6;

public class PH_Monitor{
    private float valuePh;
    private String manufacturer;
    public PH_Monitor(String manufacturer,float valuePh){
        this.valuePh=valuePh;
        this.manufacturer=manufacturer;
    }

    public float getValuePh() {
        return valuePh;
    }

    public void setValuePh(float valuePh) {
        this.valuePh = valuePh;
    }
    public void PH_Sensor(){
        boolean status=false;
        while(!status)
        {
            if(valuePh>=6.0f && valuePh<=7.5f){
                System.out.println("The value of PH is in parameters");
                status=true;
            }
            else if(valuePh>=4.5 && valuePh<=6.0f-0.2f){
                System.out.println("Adding PH");
                System.out.println(getValuePh());
                addPH();

            }
            else if(valuePh<=9.5 && valuePh>=7.5f+0.2f){
                System.out.println("Decreasing PH");
                System.out.println(getValuePh());
                decreasePH();
            }
            else if(valuePh<=4.5 || valuePh>=9.5) {
                System.out.println("It's not possilble to change the PH level");
                status=true;
            }
        }
    }
    public void addPH(){
        valuePh+=0.3f;
    }
    public void decreasePH(){
        valuePh-=0.3f;
    }
}
