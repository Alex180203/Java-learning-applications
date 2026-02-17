package isp.lab3.exercise1;

public class Tree {
    private int height;

    public Tree(){
        this.height=15;
    }

    public int getHeight() {
        return height;
    }

    public void grow(int h){
        this.height+=h;
    }

    @Override
    public String toString() {
        return "Tree{" +
                "height=" + height +
                '}';
    }
}
