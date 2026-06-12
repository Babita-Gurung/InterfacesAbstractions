package interfaces;

//EmergencyVehicle is an interface which is inheriting properties of another interface Vehicle
//we do this when we have to create a new interface but most of the properties are same as the existing interface
public interface EmergencyVehicle extends Vehicle {
    public void flashersOn();
    public void flashersOff();
    public void sirenOn();
    public void sirenOff();
}
