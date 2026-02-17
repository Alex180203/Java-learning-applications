package isp.lab8.airways;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Data

public class AirPlaneRouteManagement {
    private Map<String, List<Waypoint>> paths = new HashMap<>();

    public void createFolder(String folder_name) {
        File f = new File(folder_name);
        if (!f.exists()) {
            f.mkdirs();
        } else {
            System.out.println("The folder already exists!");
        }
    }

    public double getDistance() {
        double distance = 0.0;
        for (Map.Entry<String, List<Waypoint>> entry : paths.entrySet()) {
            List<Waypoint> paths = entry.getValue();
            for (int i = 1; i < paths.size(); i++) {
                distance+=WaypointDistanceCalculator.calculateDistance(paths.get(i-1).getLatitude(),paths.get(i-1).getLongitude(),paths.get(i).getLatitude(),paths.get(i).getLongitude());
            }
        }
        return distance;
    }

    public void AddRoute(String pathName, List<Waypoint> waypoint) throws Exception {
        if (paths.containsKey(pathName)) {
            System.out.println("A path with this name already exists!");
        } else {
            paths.put(pathName, new ArrayList<>(waypoint));

            String folderName = "./routes/" + pathName;
            createFolder(folderName);

            File routesFolder = new File(folderName);
            File wayPointWrite = new File(pathName);

            ObjectMapper objectMapper = new ObjectMapper();
            for (int i = 0; i < waypoint.size(); i++) {
                Waypoint waypoint1 = waypoint.get(i);
                File waypointFile = new File(routesFolder, waypoint1.getName() + ".json");

                try {
                    objectMapper.writeValue(waypointFile, waypoint1);
                    System.out.println("Route saved: " + pathName + " to " + routesFolder);
                } catch (Exception e) {
                    System.out.println("Error saving waypoint: " + e.getMessage());
                }
            }
        }
    }

    public List<Waypoint> getRoutes(String pathName) {
        return paths.get(pathName);
    }

    public void deleteRoute(String pathName) {
        if (paths.containsKey(pathName)) {
            paths.remove(pathName);
            File dir = new File("./routes/"+pathName);
            if (dir.exists()) {
                File[] files = dir.listFiles();
                if (files != null) {
                    for (File file1 : files) {
                        file1.delete();
                        dir.delete();
                    }
                }
                paths.remove(pathName);
                System.out.println("The route has been deleted! " + pathName);
            }
        }
    }

    public void loadRoutes() {
        for (Map.Entry<String, List<Waypoint>> entry : paths.entrySet()) {
            String routePath="./Routes/"+entry.getKey();
            System.out.println(entry.getKey() + ":" + entry.getValue().size()+"->"+routePath);
        }
    }

}
