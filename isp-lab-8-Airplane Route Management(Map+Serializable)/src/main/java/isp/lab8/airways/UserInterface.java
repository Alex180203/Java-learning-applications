package isp.lab8.airways;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    AirPlaneRouteManagement routeManager = new AirPlaneRouteManagement();
    List<Waypoint> waypoints = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    int no_way;
    int index;
    String nameRoute = "";
    String waypoint_name = "";
    double latitude;
    double longitude;
    double altitude;

    public void menu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("Welcome! Choose your option");
            System.out.println("1:Add route");
            System.out.println("2:Calculate distance");
            System.out.println("3:Delete route");
            System.out.println("4:List the routes");
            System.out.println("5:Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    boolean choice1 = false;
                    while (!choice1) {
                        System.out.println("Enter route name :");
                        nameRoute = scanner.nextLine();

                        System.out.println("Introduce the number of waypoints: ");
                        no_way=scanner.nextInt();
                        scanner.nextLine();
                        for(int i=0;i<no_way;i++) {
                            index = i;
                            System.out.println("Entry the details of waypoint: ");
                            System.out.println("Introduce the name of waypoint: ");
                            waypoint_name=scanner.nextLine();

                            System.out.println("Enter latitude for waypoint " + (i + 1) + ": ");
                            double latitude = Double.parseDouble(scanner.nextLine());

                            System.out.print("Enter longitude for waypoint " + (i + 1) + ": ");
                            double longitude = Double.parseDouble(scanner.nextLine());

                            System.out.print("Enter altitude for waypoint " + (i + 1) + ": ");
                            double altitude = Double.parseDouble(scanner.nextLine());

                            Waypoint waypoint = new Waypoint(index, waypoint_name, latitude, longitude, altitude);
                            waypoints.add(waypoint);
                        }
                        try {
                            routeManager.AddRoute(nameRoute, waypoints);
                            System.out.println("The route has been added!");
                            choice1 = true;
                        } catch (Exception e) {
                            System.out.println("Error in adding route: " + e.getMessage());
                        }
                    }
                    break;
                case 2:
                    double distance= routeManager.getDistance();
                    System.out.println("The total distance of route is: " + distance);
                    break;
                case 3:
                    System.out.println("Introduce the route to be deleted: ");
                    routeManager.deleteRoute(scanner.nextLine());
                    break;
                case 4:
                    System.out.println("Show the details about roots: ");
                    routeManager.loadRoutes();
                    break;
                case 5:
                    System.out.println("Goodbye!...");
                    exit=true;
                    break;
                default:
                    System.out.println("Invalid option!");
            }

        }
    }
}

