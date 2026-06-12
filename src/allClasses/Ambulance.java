package allClasses;

import interfaces.EmergencyVehicle;

//Ambulance is a class which is implementing EmergencyVehicle
//Ambulance needs to implement all the methods of EmergencyVehicle and Vehicle because EmergencyVehicle is an interface that extends Vehicle interface
public class Ambulance implements EmergencyVehicle {
    @Override
    public void flashersOn() {
        System.out.println("Ambulance can turn on the flash.");
    }

    @Override
    public void flashersOff() {
        System.out.println("Ambulance can turn off the flash.");
    }

    @Override
    public void sirenOn() {
        System.out.println("Ambulance can turn on the siren.");
    }

    @Override
    public void sirenOff() {
        System.out.println("Ambulance can turn off the flash.");
    }

    @Override
    public void moveForward(int milesPerHour) {
        System.out.println("Ambulance can mve forward.");
    }

    @Override
    public void moveBackward(int milesPerHour) {
        System.out.println("Ambulance can move backward.");
    }

    @Override
    public void stop() {
        System.out.println("Ambulance can stop.");
    }

    @Override
    public void turnLeft() {
        System.out.println("Ambulance can turn left.");
    }

    @Override
    public void turnRight() {
        System.out.println("Ambulance can turn right.");
    }

    @Override
    public void engineOn() {
        System.out.println("Ambulance can turn engine on.");
    }

    @Override
    public void engineOff() {
        System.out.println("Ambulance can turn off engine.");
    }
}
