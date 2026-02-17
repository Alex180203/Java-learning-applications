package isp.lab3.exercise4;

public class MyPoint {
    private int x;
    private int y;
    private int z;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public MyPoint(){
        this.x=0;
        this.y=0;
        this.z=0;
    }
    double x1=new Double(x);
    double y1=new Double(y);
    double z1=new Double(z);
    public MyPoint(double x1,double y1,double z1){

        this.x1=x1;
        this.y1=y1;
        this.z1=z1;
    }

    public void set(int x,int y,int z){
        this.z=z;
        this.y=y;
        this.x=x;
    }

    @Override
    public String toString() {
        return "MyPoint{" +
                "x=" + x +
                ", y=" + y +
                ", z=" + z +
                '}';
    }

    public double distance(double x2,double y2,double z2){
        double dx=this.x1-x2;
        double dy=this.y1-y2;
        double dz=this.z1-z2;

        double squaredDistance = dx*dx+dy*dy+dz*dz;
        return Math.sqrt(squaredDistance);
    }

    public double distance1(MyPoint points){
        double dx=this.x1- points.x1;
        double dy=this.y1- points.y1;
        double dz=this.z1-points.z1;

        double squaredDistance = dx*dx+dy*dy+dz*dz;
        return Math.sqrt(squaredDistance);
    }


}
