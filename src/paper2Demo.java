import java.util.Stack;


class ParkingArea {
    private Vehicle vehicles[];
    private String name;
    ParkingArea(String name, int capacity) {
        this.name = name;
        if (capacity > 300)
            capacity = 300;
        this.vehicles = new Vehicle[capacity];
    }
    String getName() {
        return name;
    }
    public int getCapacity() {
        return vehicles.length;
    }
    public int findVehicle(String reg) {
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] != null &&
                    vehicles[i].getRegistration().equals(reg)) {
                return i;
            }
        }
        return -1;
    }
    public int addVehicle(Vehicle v) {
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] == null) {
                    vehicles[i] = v;
                    return i;
            }
        }
        return -1;
    }
    public Vehicle removeVehicle(String reg) {
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i].getRegistration().equals(reg)) {
                    Vehicle temp = vehicles[i];
                    vehicles[i] = null;
                    return temp;
            }
        }
        return null;
    }
}

class Vehicle {
    private String registration;
    private byte colour;
    private boolean broken;
    public final static byte BLACK = 1;
    public final static byte WHITE = 2;
    public final static byte BLUE = 3;
    public final static byte RED = 4;
    public final static byte GREEN = 5;
    private final static double ADMIN_FEE = 3;
    public Vehicle() {}
    public Vehicle(String registration) {
        this.registration = registration;
    }

    public Vehicle(String registration, byte colour) {
        this.registration = registration;
        this.colour = colour;
    }

    public void setBroken(boolean broken) {
        this.broken = broken;
    }

    public void setColour(byte colour) {
        this.colour = colour;
    }

    public boolean getBroken() {
        return broken;
    }

    public String getRegistration() {
        return registration;
    }

    public static char getKind(Vehicle v) {
        if (v instanceof Motorbike) return 'm';
        else if (v instanceof Car) return 'c';
        else return 'v';
    }

    public double pay(int hours) {
        if (hours <= 5) {
            return ADMIN_FEE;
        }
        return 0;
    }
}


class Car extends Vehicle {
    public static double hourlyFee = 3.5;
    public double pay(int hours) {
        return hours * hourlyFee + super.pay(hours);
    }
}


class Motorbike extends Vehicle {
    public static double hourlyFee = 2.5;
    public double pay(int hours) {
        return hours * hourlyFee + super.pay(hours);
    }
}

/*
class stack{

    Vehicle[] vehicles;
    int capacity=300;
    int vehicleCount = 0;

    public stack(){
        this.vehicles = new Vehicle[capacity];
    }
    public boolean isEmpty(){
      return vehicleCount==0;
    }
    public boolean isFull(){
       return this.vehicleCount==300;
    }
    public void push (Vehicle v){
        if (!isFull()) {
            vehicles[vehicleCount] = v;
            vehicleCount++;
        }
        else {
            System.out.println("No parking space available");
        }
    }
    public void pop(){
        if (isEmpty()){
            System.out.println("There are no cars in the stack");
        }
        else this.vehicles[vehicleCount-1]=null;
        vehicleCount--;
    }
    public static void staffRemoveCar(Stack stack, String reg){
        Stack temp = new Stack();
    }
}
*/
public class paper2Demo {

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("X1234567");
        v1.setColour(Vehicle.BLACK);
        ParkingArea p = new ParkingArea("City Parking", 10);
        int pos = p.addVehicle(v1);
        System.out.println("Vehicle added at: " + pos);

        System.out.println("Found at: " +
                p.findVehicle("X1234567"));

        Vehicle removed =
                p.removeVehicle("X1234567");

        System.out.println(
                removed.getRegistration() + " removed");
    }
}