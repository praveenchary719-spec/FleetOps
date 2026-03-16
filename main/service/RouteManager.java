package main.service;

import java.util.HashMap;
import main.model.Route;

public class RouteManager {

    HashMap<String, Route> routes = new HashMap<>();

    public void addRoute(Route r) {
        routes.put(r.getRouteID(), r);
    }

    public void showRoutes() {

        for(Route r : routes.values())
            r.displayRoute();
    }
}