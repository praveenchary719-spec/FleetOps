package main;

import java.util.Scanner;

import main.model.*;
import main.service.*;
import main.util.*;

public class FleetOpsApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FleetManager fleet = new FleetManager();
        TripManager trips = new TripManager();
        MaintenanceManager maintenance = new MaintenanceManager();
        IncidentManager incidentManager = new IncidentManager();
        DriverRotationQueue drivers = new DriverRotationQueue();
        UndoStack undo = new UndoStack();

        while (true) {

            System.out.println("\n--- FleetOps Menu ---");

            System.out.println("1 Add Vehicle");
            System.out.println("2 Show Vehicles");
            System.out.println("3 Add Driver");
            System.out.println("4 Get Next Driver");
            System.out.println("5 Add Trip Request");
            System.out.println("6 Process Trip");
            System.out.println("7 Report Breakdown");
            System.out.println("8 Handle Emergency");
            System.out.println("9 Undo Action");
            System.out.println("10 Report Incident");
            System.out.println("11 Handle Incident");
            System.out.println("12 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Vehicle ID: ");
                    String vid = sc.next();

                    System.out.print("Type: ");
                    String type = sc.next();

                    System.out.print("Mileage: ");
                    int mileage = sc.nextInt();

                    fleet.addVehicle(new Vehicle(vid, type, mileage, "Active"));
                    undo.pushAction("Added Vehicle " + vid);

                    break;

                case 2:

                    fleet.showVehicles();
                    break;

                case 3:

                    System.out.print("Driver ID: ");
                    String did = sc.next();

                    System.out.print("Name: ");
                    String name = sc.next();

                    drivers.addDriver(new Driver(did, name));

                    break;

                case 4:

                    Driver d = drivers.getNextDriver();

                    if (d != null)
                        System.out.println("Assigned Driver: " + d.getName());
                    else
                        System.out.println("No drivers available.");

                    break;

                case 5:

                    System.out.print("Trip ID: ");
                    String tid = sc.next();

                    trips.addTripRequest(tid);

                    break;

                case 6:

                    String tripID = trips.processTripRequest();

                    if (tripID != null) {

                        System.out.print("Vehicle ID: ");
                        String v = sc.next();

                        Driver driver = drivers.getNextDriver();

                        if(driver == null){
                            System.out.println("No drivers available.");
                            break;
                        }

                        Trip trip = new Trip(tripID, v, driver.getDriverID(), "R1", 10);
                        trips.completeTrip(trip);
                    }

                    break;

                case 7:

                    System.out.print("Vehicle ID: ");
                    String vID = sc.next();

                    sc.nextLine();

                    System.out.print("Issue: ");
                    String issue = sc.nextLine();

                    System.out.print("Priority (1-10): ");
                    int priority = sc.nextInt();

                    maintenance.reportIssue(vID, issue, priority);

                    break;

                case 8:

                    maintenance.handleEmergency();
                    break;

                case 9:

                    undo.undo();
                    break;

                case 10:

                    System.out.print("Incident ID: ");
                    String iid = sc.next();

                    System.out.print("Vehicle ID: ");
                    String vid2 = sc.next();

                    System.out.print("Driver ID: ");
                    String did2 = sc.next();

                    sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Severity (1-10): ");
                    int sev = sc.nextInt();

                    incidentManager.reportIncident(
                            new IncidentReport(iid, vid2, did2, desc, sev));

                    break;

                case 11:

                    incidentManager.handleIncident();
                    break;

                case 12:

                    System.exit(0);
            }
        }
    }
}