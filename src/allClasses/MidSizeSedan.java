package allClasses;

import interfaces.Trackable;
import interfaces.Vehicle;

//MidSizeSedan is a class that needs to implement all the methods of interfaces Vehicle and Trackable
//With interfaces we can implement as many as we can
public class MidSizeSedan implements Vehicle, Trackable {
    @Override
    public void moveForward(int milesPerHour) {
        System.out.println("MidSizeSedan can move forward.");
    }

    @Override
    public void moveBackward(int milesPerHour) {
        System.out.println("MidSizeSedan can move backward.");
    }

    @Override
    public void stop() {
        System.out.println("MidSizeSedan can stop.");
    }

    @Override
    public void turnLeft() {
        System.out.println("MidSizeSedan can turn left");
    }

    @Override
    public void turnRight() {
        System.out.println("MidSizeSedan can turn right.");
    }

    @Override
    public void engineOn() {
        System.out.println("MidSizeSedan can engine on.");
    }

    @Override
    public void engineOff() {
        System.out.println("MidSizeSedan can engine off.");
    }

    @Override
    public void sendCurrentLocation() {
        System.out.println("MidSizeSedan can send current location.");
    }

    @Override
    public void beaconOn() {
        System.out.println("MidSizeSedan can do beacon on.");
    }

    @Override
    public void beaconOff() {
        System.out.println("MidSizeSedan can do beacon off.");
    }
}
