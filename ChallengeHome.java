import java.util.Scanner;

interface RemoteControllable { void connectToWifi(); }
interface PowerSaving { String getEnergyRating(); }

abstract class Device {
    String brand;
    Device(String brand) { this.brand = brand; }
    abstract void turnOn();
}

class SmartTV extends Device implements RemoteControllable, PowerSaving {
    SmartTV(String brand) { super(brand); }
    @Override
    public void turnOn() { System.out.println(brand + " TV Powering On..."); }
    @Override
    public void connectToWifi() { System.out.println(brand + " connecting to WiFi..."); }
    @Override
    public String getEnergyRating() { return "A++"; }
}

public class ChallengeHome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter TV Brand: ");
        String brand = sc.nextLine();
        
        SmartTV tv = new SmartTV(brand);
        System.out.println("Action: 1.Power 2.WiFi");
        int c = sc.nextInt();
        
        if(c == 1) tv.turnOn();
        else tv.connectToWifi();
        
        sc.close();
    }
}