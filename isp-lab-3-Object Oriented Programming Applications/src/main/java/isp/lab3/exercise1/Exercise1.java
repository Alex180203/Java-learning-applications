package isp.lab3.exercise1;

public class Exercise1 {
    public static void main(String[] args) {
        Tree pom1 = new Tree();

        System.out.println("Height before the growing: " + pom1.getHeight());

        pom1.grow(5);
        System.out.println("Height after the growing: " + pom1.getHeight());

        System.out.println(pom1.toString());

    }
}
