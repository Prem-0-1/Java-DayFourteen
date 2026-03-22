import java.util.Scanner;

interface GPS { void getCoordinates(); }

abstract class Transport {
    String id;
    Transport(String id) { this.id = id; }
    abstract void dispatch();
}

class DeliveryDrone extends Transport implements GPS {
    DeliveryDrone(String id) { super(id); }
    @Override
    void dispatch() { System.out.println("Drone " + id + " dispatched."); }
    @Override
    public void getCoordinates() { System.out.println("GPS: 40.7N, 74.0W"); }
}

class Truck extends Transport {
    Truck(String id) { super(id); }
    @Override
    void dispatch() { System.out.println("Truck " + id + " dispatched."); }
}

public class ChallengeLogistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tracking ID: ");
        String id = sc.nextLine();
        System.out.println("Type: 1.Drone 2.Truck");
        int type = sc.nextInt();

        Transport t = (type == 1) ? new DeliveryDrone(id) : new Truck(id);
        t.dispatch();
        
        if(t instanceof GPS) ((GPS)t).getCoordinates();
        sc.close();
    }
}