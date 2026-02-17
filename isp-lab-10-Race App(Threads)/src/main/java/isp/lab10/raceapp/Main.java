package isp.lab10.raceapp;


import javax.swing.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        PlaySound ps=new PlaySound();
        RaceTime raceTime=new RaceTime();
        JFrame frame = new JFrame("Car Race");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SemaphorePanel semaphorePanel = new SemaphorePanel();
        CarPanel carPanel = new CarPanel(semaphorePanel);


        Car car1 = new Car("Red car", carPanel);
        Car car2 = new Car("Blue car", carPanel);
        Car car3 = new Car("Green car", carPanel);
        Car car4 = new Car("Yellow car", carPanel);


        frame.getContentPane().add(carPanel);
        frame.pack();
        frame.setBounds(300,300,450,300);
        frame.setVisible(true);

        SemaphoreThread semaphoreThread = new SemaphoreThread(semaphorePanel);
        semaphoreThread.start();

        semaphoreThread.join();
        System.out.println("Race!");


        ps.playSound();

        raceTime.start();
        car1.start();
        car2.start();
        car3.start();
        car4.start();

        car1.join();
        car2.join();
        car3.join();
        car4.join();

        raceTime.stop_race();
        raceTime.join();

        ps.stopSound();
    }
}
