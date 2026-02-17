package isp.lab3.exercise3;

public class Exercise3 {
    public static void main(String[] args) {
        Vehicle masina =new Vehicle("Audi","A4",210,'D');
        Vehicle masina1 =new Vehicle("Dacia","Logan",160,'B');

        System.out.println("The caracteristics of Masina: " + masina);
        System.out.println("The caracteristics of Masina1: " + masina1);

        System.out.println(masina.equals(masina1));



    }
}
