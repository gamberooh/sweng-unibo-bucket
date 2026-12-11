import java.util.LinkedList;
import java.util.Queue;

// 1. Mediator: definisce solo il protocollo di comunicazione
interface ControlTower {
    void registerAircraft(Aircraft a);
    void landingReq(Aircraft a);
    void notifyFreeStrip();
}

// 2. ConcreteMediator: gestisce stato della pista e coda di attesa
class AirportTower implements ControlTower {
    private boolean stripFree = true;
    private final Queue<Aircraft> waitingQueue = new LinkedList<>();

    @Override
    public void registerAircraft(Aircraft a) {
        System.out.println("[Tower] Registered: " + a.getId());
    }

    @Override
    public void landingReq(Aircraft a) {
        if (stripFree) {
            stripFree = false;
            a.land();
        } else {
            waitingQueue.offer(a);
            a.holdPosition();
        }
    }

    @Override
    public void notifyFreeStrip() {
        System.out.println("[Tower] Strip is now free.");
        stripFree = true;
        Aircraft next = waitingQueue.poll();
        if (next != null) {
            landingReq(next); // Autorizza automaticamente il prossimo in coda
        }
    }
}

// 3. Colleague: conosce SOLO la torre, mai gli altri velivoli
abstract class Aircraft {
    protected final ControlTower ct;
    private final String id;

    protected Aircraft(ControlTower ct, String id) {
        this.ct = ct;
        this.id = id;
        this.ct.registerAircraft(this);
    }

    public String getId() { return id; }

    // Azioni verso il Mediator
    public void requestLanding() {
        System.out.println("[" + id + "] Requesting landing...");
        ct.landingReq(this);
    }

    public void leaveStrip() {
        System.out.println("[" + id + "] Left the strip.");
        ct.notifyFreeStrip();
    }

    // Reazioni agli ordini del Mediator
    public abstract void land();
    public abstract void holdPosition();
}

// 4. ConcreteColleagues
class Airplane extends Aircraft {
    public Airplane(ControlTower ct, String id) { super(ct, id); }

    @Override
    public void land() { System.out.println("[" + getId() + "] Landing on runway."); }

    @Override
    public void holdPosition() { System.out.println("[" + getId() + "] Circling at 3000ft, waiting..."); }
}

class Cargo extends Aircraft {
    public Cargo(ControlTower ct, String id) { super(ct, id); }

    @Override
    public void land() { System.out.println("[" + getId() + "] Heavy landing initiated."); }

    @Override
    public void holdPosition() { System.out.println("[" + getId() + "] Holding pattern outside airspace."); }
}

class Helicopter extends Aircraft {
    public Helicopter(ControlTower ct, String id) { super(ct, id); }

    @Override
    public void land() { System.out.println("[" + getId() + "] Descending vertically."); }

    @Override
    public void holdPosition() { System.out.println("[" + getId() + "] Hovering in standby zone."); }
}

// 5. Test
public class Mediator {
    public static void main(String[] args) {
        ControlTower tower = new AirportTower();

        Aircraft flight101 = new Airplane(tower, "AZ-101");
        Aircraft cargo55 = new Cargo(tower, "DHL-55");
        Aircraft heli9 = new Helicopter(tower, "ELI-09");

        System.out.println();
        flight101.requestLanding(); // Pista libera -> atterra subito
        cargo55.requestLanding();   // Pista occupata -> va in coda
        heli9.requestLanding();     // Pista occupata -> va in coda

        System.out.println();
        flight101.leaveStrip();     // Libera pista -> la torre fa atterrare DHL-55
        cargo55.leaveStrip();       // Libera pista -> la torre fa atterrare ELI-09
    }
}