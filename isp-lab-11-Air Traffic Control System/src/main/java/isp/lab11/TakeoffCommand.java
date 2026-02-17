package isp.lab11;

public class TakeoffCommand extends AtcCommand {
    private int altitude;
    public TakeoffCommand(AtcCommandType command, int altitude) {
        super(command);
        this.altitude = altitude;
    }

    public int getAltitude() {
        return altitude;
    }

    @Override
    public String toString() {
        return super.toString() + "with the altitude of " + altitude;
    }
}
