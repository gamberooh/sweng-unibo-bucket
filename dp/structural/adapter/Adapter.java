/**
 * Simple Adapter design pattern implementation
 * Scope: we need to use an AmericanDevice using an European socket
 * EuropeanPlug: Target
 * AmericanDevice: Adaptee
 * VoltageAdapter: Adapter
 */

abstract class EuropeanPlug {
    public abstract void provide220V();

}


class VoltageAdapter extends EuropeanPlug {
    private AmericanDevice dev ;

    public VoltageAdapter(AmericanDevice dev) {
        this.dev = dev;
    }

    @Override
    public void provide220V() {
        System.out.println("[Conversione] 220V -> 110V");
        dev.provide110V();
    }
}


class AmericanDevice {

    public void provide110V() {
        System.out.println("[provided volts] 110V");
    }    

}


class Adapter {
    // client
    public static void main(String[] args) {
        AmericanDevice usDev = new AmericanDevice();
        EuropeanPlug euPlug = new VoltageAdapter(usDev);
        euPlug.provide220V();
    }
}