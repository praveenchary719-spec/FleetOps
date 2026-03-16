package main.service;

import java.util.LinkedList;
import main.model.FuelLog;

public class FuelManager {

    LinkedList<FuelLog> logs = new LinkedList<>();

    public void addFuelLog(FuelLog log) {
        logs.add(log);
    }

    public void showLogs() {

        for(FuelLog l : logs)
            l.display();
    }
}