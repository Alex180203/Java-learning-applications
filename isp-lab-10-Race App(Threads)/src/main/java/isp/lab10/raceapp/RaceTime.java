package isp.lab10.raceapp;

public class RaceTime extends Thread{
    private double startTime;
    private boolean bool_run;

    public RaceTime (){
        this.bool_run=false;
    }
    @Override
    public void run(){
        startTime=System.currentTimeMillis();
        bool_run=true;

        while (bool_run) {
            try {
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
            double endTime = System.currentTimeMillis();
            double durationTime = endTime - startTime;
            System.out.println("The duration of race is: " + durationTime / 1000 + " seconds.");

    }
    public void stop_race(){
        this.bool_run=false;
    }
}
