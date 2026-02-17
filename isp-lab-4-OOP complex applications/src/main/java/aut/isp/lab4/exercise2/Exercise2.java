package aut.isp.lab4.exercise2;

import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        FishFeeder f1=new FishFeeder("Mancatoare","Smecheros Mare",13);
        Scanner scanner = new Scanner(System.in);
        int actiune;

        while(true){
            System.out.println("Select your option: ");
            System.out.println("1:Feed\n2:Fill\n3:Display");
            actiune = scanner.nextInt();
            System.out.println();
            switch (actiune){
                case 1:
                    f1.feed();
                    break;
                case 2:
                    f1.fillUp();
                    break;
                case 3:
                    f1.Display();
                    break;
                default:
                    System.out.println("Select again!");
            }
        }

    }
}
