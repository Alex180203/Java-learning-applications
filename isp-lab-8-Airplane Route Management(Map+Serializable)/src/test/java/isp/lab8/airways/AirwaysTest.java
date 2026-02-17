package isp.lab8.airways;

import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class AirwaysTest {
    AirPlaneRouteManagement routeManager=new AirPlaneRouteManagement();
    @Test
    public void testAddRoute() throws Exception {
        List <Waypoint> waypointList=new ArrayList<>();
        waypointList.add(new Waypoint(0, "Route1", 40.7128, 45.0060, 10));
        waypointList.add(new Waypoint(1, "Route2", 40.7128, 45.0060, 10));

        routeManager.AddRoute("Tgjiu-Cluj",waypointList);
        assertNotNull(routeManager.getRoutes("Tgjiu-Cluj"));
        assertEquals(2, routeManager.getRoutes("Tgjiu-Cluj").size());
    }
    @Test
    public void testCalculateDistance() throws Exception{
        List <Waypoint> waypointList=new ArrayList<>();
        waypointList.add(new Waypoint(0, "Route1", 40.7128, 45.0060, 10));
        waypointList.add(new Waypoint(1, "Route2", 40.7128, 45.0060, 10));

        routeManager.AddRoute("Tgjiu-Cluj",waypointList);
        double distance_exp=0;
        double distance= routeManager.getDistance();
        assertEquals(distance_exp ,distance,0.001);
    }
    @Test
    public void testDeleteRoute() throws Exception{
        List <Waypoint> waypointList=new ArrayList<>();
        waypointList.add(new Waypoint(0, "Route1", 40.7128, 45.0060, 10));
        waypointList.add(new Waypoint(1, "Route2", 40.7128, 45.0060, 10));

        routeManager.AddRoute("Tgjiu-Cluj",waypointList);
        routeManager.deleteRoute("Tgjiu-Cluj");
        assertNull(routeManager.getRoutes("Tgjiu-Cluj"));
    }

}
