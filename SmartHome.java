interface RemoteControllable {
    void connectToWifi();
}

interface PowerSaving {
    String getEnergyRating();
}

abstract class Device {
    String brand;
    Device(String brand) { 
        this.brand = brand; 
    }
    // Fixed: changed from 'trunOn' to 'turnOn' to match implementation
    abstract void turnOn(); 
}

class SmartTV extends Device implements RemoteControllable, PowerSaving {
    SmartTV(String brand) { 
        super(brand); 
    }

    @Override
    public void turnOn() { 
        System.out.println(brand + " TV is booting up..."); 
    }

    @Override
    public void connectToWifi() { 
        System.out.println("Connecting to Home_5G..."); 
    }

    @Override
    public String getEnergyRating() { 
        return "A++"; 
    }
}

// THIS IS THE MAIN ENTRY POINT
public class SmartHome { 
    public static void main(String[] args) {
        // TC 1: Device reference (Upcasting)
        Device d = new SmartTV("Sony");
        d.turnOn(); 

        // TC 2: Interface reference (Interface Polymorphism)
        RemoteControllable r = new SmartTV("LG");
        r.connectToWifi();

        // TC 3: Logic Check
        System.out.println("\n--- Technical Logic Check ---");
        System.out.println("Note: r.turnOn() would fail at compile-time because ");
        System.out.println("the RemoteControllable 'lens' doesn't know about Device methods.");
    }
}