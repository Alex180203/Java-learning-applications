package isp.lab7.safehome;

import javax.naming.OperationNotSupportedException;
import java.time.LocalDateTime;
import java.util.*;

public class DoorLockController implements ControllerInterface {
    private Map<Tenant, AccessKey> validAccess = new HashMap<>();
    private DoorStatus doorStatus=DoorStatus.CLOSE;
    private Door door=new Door(doorStatus);
    private int failedAtt=0;
    private boolean isLock=true;
    private Set<Tenant> tenants=new HashSet<>();
    private Set <AccessKey> accessKeys=new HashSet<>();
    private List<AccessLog> accessLogs = new ArrayList<>();
    public DoorLockController() {
        tenants.add(new Tenant("Ion"));
        accessKeys.add(new AccessKey("1234"));
        validAccess.put(new Tenant("Ion"), new AccessKey("1234"));
    }

    @Override
    public DoorStatus enterPin(String pin) throws Exception {
        boolean ok=false;
        String operation="Fail!";
        String errorMsg="";
        LocalDateTime dateTime=LocalDateTime.now();
        try {
            for (Map.Entry<Tenant, AccessKey> e : validAccess.entrySet()) {
                if (e.getValue().getPin().equals(pin)) {
                    isLock = false;
                    failedAtt = 0;
                    ok = true;
                    operation = "Success";

                    if (door.getStatus() == DoorStatus.CLOSE) {
                        door.setStatus(DoorStatus.OPEN);
                    }
                    else {
                        door.setStatus(DoorStatus.CLOSE);
                    }
                    accessLogs.add(new AccessLog(e.getKey().getName(), operation, errorMsg, dateTime, doorStatus));
                    return door.getStatus();

                }
            }
            if (!ok) {
                failedAtt++;
                if (failedAtt >= 3) {
                    isLock = true;
                    errorMsg = "Too many Attempts!";
                    throw new TooManyAttemptsExceptions(pin);

                }
                accessLogs.add(new AccessLog("Error", operation, errorMsg, dateTime, doorStatus));
                errorMsg = "Invalid Pin";
                throw new InvalidPinException(pin);
            }
        } catch (Exception e) {
            errorMsg = e.getMessage();
            throw e;
        }
        return doorStatus;
    }

    @Override
    public void addTenant(String pin, String name) throws Exception {
        String operation="Fail!";
        String errorMsg="";
        LocalDateTime dateTime=LocalDateTime.now();
        try {
            for (Tenant tenant1 : tenants) {
                if (tenant1.getName().equals(name)) {
                    operation = "Fail!";
                    dateTime = LocalDateTime.now();
                    accessLogs.add(new AccessLog(tenant1.getName(), operation, errorMsg, dateTime, doorStatus));
                    throw new TenantAlreadyExistsException(name);
                }
            }
            Tenant tenant1 = new Tenant(name);
            validAccess.put(tenant1, new AccessKey(pin));
            tenants.add(tenant1);
            operation = "Success!";
            accessLogs.add(new AccessLog(tenant1.getName(), operation, errorMsg, dateTime, doorStatus));
        } catch (Exception e) {
            errorMsg = e.getMessage();
        }
    }

    @Override
    public void removeTenant(String name) throws Exception {
        boolean ok=false;
        for(Tenant tenant1:tenants) {
            if(tenant1.getName().equals(name)) {
                validAccess.remove(tenant1);
                ok=true;
            }
        }
        if(!ok) {
            throw new TenantNotFoundException("The user '%s' cannot be found!" + name);
        }
    }
    public List<AccessLog> getAccessLogs(){
        return accessLogs;
    }
}
