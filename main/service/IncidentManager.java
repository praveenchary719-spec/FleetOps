package main.service;

import java.util.PriorityQueue;
import main.model.IncidentReport;

public class IncidentManager {

    PriorityQueue<IncidentReport> incidents =
            new PriorityQueue<>((a,b) -> b.getSeverity() - a.getSeverity());

    public void reportIncident(IncidentReport report) {

        incidents.offer(report);
        System.out.println("Incident Reported.");
    }

    public void handleIncident() {

        if(incidents.isEmpty()){
            System.out.println("No incidents.");
            return;
        }

        IncidentReport r = incidents.poll();

        System.out.println("Handling Incident:");
        r.display();
    }
}