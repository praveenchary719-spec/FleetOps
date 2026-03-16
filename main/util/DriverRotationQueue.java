package main.util;

import java.util.LinkedList;
import java.util.Queue;
import main.model.Driver;

public class DriverRotationQueue {

    private Queue<Driver> driverQueue = new LinkedList<>();

    public void addDriver(Driver d) {
        driverQueue.offer(d);
    }

    public Driver getNextDriver() {

        int size = driverQueue.size();

        for(int i = 0; i < size; i++) {

            Driver d = driverQueue.poll();

            if(d.isAvailable()) {

                d.setAvailable(false); // driver now busy
                driverQueue.offer(d);
                return d;

            }

            driverQueue.offer(d);
        }

        return null; // no available driver
    }

    public void releaseDriver(String driverID) {

        for(Driver d : driverQueue) {

            if(d.getDriverID().equals(driverID)) {

                d.setAvailable(true);
                return;

            }

        }

    }

    public void showDrivers() {

        for(Driver d : driverQueue) {
            d.display();
        }

    }
}