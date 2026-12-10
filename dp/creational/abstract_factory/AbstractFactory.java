/* This file implements an educative example of the abstract factory
 * design pattern. It is a toy receipt processor and the concrete
 * implementations are receipt processors based on national standards.
 */

interface ReceiptProcessor {

    int getPrice();

    int getTax();
}

interface ReceiptNetworkManager {

    void connect();

    void disconnect();
}

interface ReceiptFactory {

    ReceiptProcessor createProcessor();

    ReceiptNetworkManager createNM();
}

class ItalianReceiptProcessor implements ReceiptProcessor {

    int price = 42;
    int IVA = 22;

    public int getPrice() {
        return this.price;
    }

    public int getTax() {
        return this.IVA;
    }
}

class FrenchReceiptProcessor implements ReceiptProcessor {

    int price = 42;
    int TVA = 20;

    public int getPrice() {
        return this.price;
    }

    public int getTax() {
        return this.TVA;
    }
}

class ItalianReceiptNetworkManager implements ReceiptNetworkManager {

    public void connect() {
        /* Connect to state infrastructure */
    }

    ;
  public void disconnect() {
        /* Disconnect from state infrastructure */
    }
;

}

class FrenchReceiptNetworkManager implements ReceiptNetworkManager {

    public void connect() {
        /* Connect to state infrastructure */
    }

    ;
  public void disconnect() {
        /* Disconnect from state infrastructure */
    }
;

}

class ItalianReceiptFactory implements ReceiptFactory {

    public ReceiptProcessor createProcessor() {
        return new ItalianReceiptProcessor();
    }

    public ReceiptNetworkManager createNM() {
        return new ItalianReceiptNetworkManager();
    }
}

class FrenchReceiptFactory implements ReceiptFactory {

    public ReceiptProcessor createProcessor() {
        return new FrenchReceiptProcessor();
    }

    public ReceiptNetworkManager createNM() {
        return new FrenchReceiptNetworkManager();
    }
}

public class AbstractFactory {

    private static void processReceipt(ReceiptFactory factory) {
        ReceiptProcessor processor = factory.createProcessor();
        ReceiptNetworkManager nm = factory.createNM();

        nm.connect();
        int price = processor.getPrice();
        int tax = processor.getTax();

        double total = price + (price * (tax / 100));
        System.out.println("Imponibile: " + price + "€ | Tassa: " + tax + "% | Totale: " + total + "€");
        nm.disconnect();
    }

    public static void main(String[] args) {
        System.err.println("[Italian]");
        ReceiptFactory itFactory = new ItalianReceiptFactory();
        processReceipt(itFactory);
        System.err.println("[French]");
        ReceiptFactory frFactory = new FrenchReceiptFactory();
        processReceipt(frFactory);
    }
;
};
