interface GPS {
    void getCoordinates();
    default void pingServer() { // Default Method
        System.out.println("Status: Online...");
    }
}

interface Autonomous {
    void selfNavigate();
}

abstract class Transport {
    String trackingId;
    Transport(String id) { this.trackingId = id; }
    abstract void dispatch();
}

class DeliveryDrone extends Transport implements GPS, Autonomous {
    DeliveryDrone(String id) { super(id); }

    @Override
    void dispatch() { System.out.println("Drone " + trackingId + " taking off..."); }

    @Override
    public void getCoordinates() { System.out.println("40.7128° N, 74.0060° W"); }

    @Override
    public void selfNavigate() { System.out.println("Calculating flight path..."); }
}

class Truck extends Transport {
    Truck(String id) { super(id); }
    @Override
    void dispatch() { System.out.println("Truck " + trackingId + " leaving warehouse..."); }
}

public class LogisticsSystem {
    public static void main(String[] args) {
        Transport[] fleet = { new DeliveryDrone("D101"), new Truck("T500") };

        for (Transport t : fleet) {
            t.dispatch();
            // TC 3: Type Checking
            if (t instanceof GPS) {
                ((GPS) t).pingServer(); // Accessing Default Method
                ((GPS) t).getCoordinates();
            }
        }
    }
}