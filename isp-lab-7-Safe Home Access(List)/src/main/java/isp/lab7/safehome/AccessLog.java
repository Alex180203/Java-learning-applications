package isp.lab7.safehome;

import java.time.LocalDateTime;

public class AccessLog {
    private String tenantName;
    private String operation;
    private String errorMessage;
    private LocalDateTime dateTime;
    private DoorStatus doorStatus;

    public AccessLog(String tenantName, String operation, String errorMessage, LocalDateTime dateTime, DoorStatus doorStatus) {
        this.tenantName = tenantName;
        this.operation = operation;
        this.errorMessage = errorMessage;
        this.dateTime = dateTime;
        this.doorStatus = doorStatus;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public DoorStatus getDoorStatus() {
        return doorStatus;
    }

    public void setDoorStatus(DoorStatus doorStatus) {
        this.doorStatus = doorStatus;
    }

    @Override
    public String toString() {
        return "\nAccessLog{" +
                "tenantName='" + tenantName + '\'' +
                ", operation='" + operation + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", dateTime=" + dateTime +
                ", doorStatus=" + doorStatus +
                '}';
    }
}
