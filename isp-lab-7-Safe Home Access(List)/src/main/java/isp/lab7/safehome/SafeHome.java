package isp.lab7.safehome;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SafeHome {
    public static void main(String[] args) throws Exception {
        Door door = new Door(DoorStatus.CLOSE);
        int choice=0;
        ControllerInterface ctrl=new DoorLockController();
        List<AccessLog> accessLogList=ctrl.getAccessLogs();
        boolean ischoosen=false;
        boolean exit=false;
        String name="";
        String pasw="";
        Scanner scanner = new Scanner(System.in);

        while(!exit) {
            System.out.println("Welcome to the app!! Choose your type of user: ");
            System.out.println("1:User");
            System.out.println("2:Admin");
            choice=scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.println("Introduce the pin!");
                        String pass = scanner.nextLine();
                        pasw=pass;
                        door.setStatus(ctrl.enterPin(pass));
                        System.out.println(door.getStatus());
                    } catch (Exception e) {
                        System.err.println("Invalid attempt: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Welcome to the admin menu!! Choose one of the options:");
                    System.out.println("1.Add Tenant");
                    System.out.println("2.Remove Tenant");
                    System.out.println("3.View Logs");
                    int choice_admin = scanner.nextInt();
                    scanner.nextLine();
                    switch (choice_admin) {
                        case 1:
                            System.out.println("\nIntroduce the name of tenant: ");
                            String name_user = scanner.nextLine();
                            name = name_user;

                            System.out.println("Introduce the pin: ");
                            String pin_user = scanner.nextLine();
                            pasw = pin_user;

                            ctrl.addTenant(pin_user, name_user);
                            break;

                        case 2:
                            System.out.println("Introduce the tenant to be removed:");
                            String tenant_out = scanner.nextLine();
                            ctrl.removeTenant(tenant_out);
                            break;

                        case 3:
                            ctrl.getAccessLogs();
                            for (AccessLog accessLog : accessLogList) {
                                System.out.println(accessLog);
                            }
                            break;
                        default:
                            System.out.println("Invalid choice!");
                            break;
                    }
                    break;
                case 3:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option!!");
            }
        }
    }
}
