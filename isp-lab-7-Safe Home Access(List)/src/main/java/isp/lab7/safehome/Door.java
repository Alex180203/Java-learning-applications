package isp.lab7.safehome;

public class Door {
    private DoorStatus status;

    public Door(DoorStatus status) {
        this.status = status;
    }

    public DoorStatus getStatus() {
        return status;
    }

    public void setStatus(DoorStatus status) {
        this.status = status;
    }

    public void lookDoor(){
        System.out.println("The door is locked!");
        status=DoorStatus.CLOSE;
    }
    public void openDoor(){
        System.out.println("The door has been opened!");
        status=DoorStatus.OPEN;
    }
}
