package main.service;

import main.model.Trip;

import java.util.LinkedList;
import java.util.Queue;

public class TripManager {

    private Queue<String> tripRequests = new LinkedList<>();
    private LinkedList<Trip> tripHistory = new LinkedList<>();

    public void addTripRequest(String tripID) {
        tripRequests.offer(tripID);
    }

    public String processTripRequest() {

        if (tripRequests.isEmpty()) {
            System.out.println("No trip requests.");
            return null;
        }

        return tripRequests.poll();
    }

    public void completeTrip(Trip trip) {

        tripHistory.add(trip);
        System.out.println("Trip Completed:");
        trip.display();
    }

    public void showTripHistory() {

        for (Trip t : tripHistory) {
            t.display();
        }
    }
}