package isp.lab11;

import java.util.UUID;

public class Aircraft implements Runnable{

    private static final String STATE_MESSAGE="Aircraft %s is %s";
    private String id;
    private String lock = UUID.randomUUID().toString();
    private AircraftState state=AircraftState.ON_STAND;
    private int Altitude;
    public Aircraft(String id) {
        this.id = id;
        FileUtils.writeMessage(id,"Aircraft "+id+" is created. Ready to take off.");
    }

    public void start(){
        Thread t = new Thread(this);
        t.start();
    }

    public void run() {
        try {
            synchronized (lock) {
                lock.wait();
            }
            this.state = AircraftState.TAXING;
            FileUtils.writeMessage(id, String.format(STATE_MESSAGE, id, state));

            Thread.sleep(10_000);

            this.state = AircraftState.TAKING_OFF;
            FileUtils.writeMessage(id, String.format(STATE_MESSAGE, id, state));
            Thread.sleep(5_000);

            int currentAlt = 0;
            while (currentAlt < this.Altitude) {
                this.state = AircraftState.ASCENDING;
                Thread.sleep(10_000);
                currentAlt += 1000;
                FileUtils.writeMessage(id, String.format(STATE_MESSAGE, id, state));
            }

            double time1=System.currentTimeMillis();
            this.state = AircraftState.CRUISING;
            FileUtils.writeMessage(id, String.format(STATE_MESSAGE, id, state));

            synchronized (lock){
                lock.wait();
            }
            double time2=System.currentTimeMillis();

            while(currentAlt!=0){
                this.state=AircraftState.DESCENDING;
                Thread.sleep(10_000);
                currentAlt-=1000;
                FileUtils.writeMessage(id,String.format(STATE_MESSAGE,id,state));
            }

            this.state=AircraftState.LANDED;
            FileUtils.writeMessage(id,String.format(STATE_MESSAGE,id,state));
            System.out.println("Time spent in 'Cruising' by Aircraft with id: %s " + id +" is: " + (time2-time1)/1000 +" seconds");
        } catch (InterruptedException ignored) {
        }
    }

    public void receiveAtcCommand(AtcCommand command){
        if((command instanceof TakeoffCommand && AircraftState.ON_STAND.equals(this.state))) {
            TakeoffCommand takeoffCommand = (TakeoffCommand) command;
            this.Altitude = takeoffCommand.getAltitude();
            synchronized (lock) {
                lock.notify();
            }
            System.out.println("Aircraft " + id + " received takeoff command with cruising altitude of: " + Altitude);
        }
        if((command instanceof LandCommand && AircraftState.CRUISING.equals(this.state))){
            synchronized (lock){
                lock.notify();
            }
        }
    }


    private enum AircraftState {
        ON_STAND,
        TAXING,
        TAKING_OFF,
        ASCENDING,
        CRUISING,
        DESCENDING,
        LANDED
    }
}
