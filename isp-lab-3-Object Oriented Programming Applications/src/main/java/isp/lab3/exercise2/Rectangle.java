package isp.lab3.exercise2;

public class Rectangle {
    private int length;
    private int width;
    private String color;

    public void setColor(String color) {
        this.color = "Red";
    }

    public void setLength(int length) {
        this.length = 2;
    }

    public void setWidth(int width) {
        this.width = 1;
    }

    public Rectangle(int length, int width){
        this.length=length;
        this.width=width;
    }

    public Rectangle(int length,int width,String color){
        this.length=length;
        this.width=width;
        this.color=color;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public String getColor(){
        return color;
    }
    public int getPerimeter(){
        return (2*(length+width));
    }
    public int getArea(){
        return (length*width);
    }

}
