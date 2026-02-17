package isp.lab11;

import java.util.Scanner;

public class Exercise {
    static Aircraft aircraft = null;
    public static boolean displayMenu(ATC atc) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("Welcome to Airtraffic Control System command center");
        System.out.println("1. Add aircraft");
        System.out.println("2. Take off command");
        System.out.println("3. Land command");
        System.out.println("4. Show aircrafts");
        System.out.println("5. Exit");

        System.out.print("Enter your command: ");
        String command = scanner.nextLine();
        String aid = null;
        int altitude =0;
        boolean stop=false;

            switch (command) {
                case "1":
                    System.out.print("Enter aircraft id: ");
                    aid = scanner.nextLine();
                    atc.addAircraft(aid);
                    aircraft = new Aircraft(aid);
                    break;
                case "2":
                    System.out.print("Send take off command to aircraft id: ");
                    aid = scanner.nextLine();
                    System.out.println("Entry the altitude: ");
                    altitude=scanner.nextInt();
                    scanner.nextLine();
                    TakeoffCommand takeoffCommand=new TakeoffCommand(AtcCommandType.TAKEOFF_CMD,altitude);
                    atc.sendCommand(aid, takeoffCommand);
                    break;
                case "3":
                    System.out.print("Send land command to aircraft id: ");
                    aid = scanner.nextLine();
                    LandCommand landCommand=new LandCommand(AtcCommandType.LAND_CMD);
                    atc.sendCommand(aid, landCommand);
                    break;
                case "4":
                    atc.showAircrafts();
                    break;
                case "5":
                    stop=true;
                    break;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
        return stop;
        }

    public static void main(String[] args) {
        ATC atc = new ATC();
        boolean stop=false;
        while(!stop){
            stop=displayMenu(atc);
        }

    }
}
