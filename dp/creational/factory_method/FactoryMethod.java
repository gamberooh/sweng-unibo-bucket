/**
 * Factory Method minimal implementation
 * Mezzo: common data interface
 * Furgone, Nave: data classes
 * LogisticCreator: factory method class
 * LogisticaMarittima, LogisitcaStradale: concrete method classes
 */

interface Mezzo {
    void consegna();
    void viaggia();
}

class Furgone implements Mezzo {
    public void consegna() {
        System.out.println("consegna: pacco");
    }
    public void viaggia() {
        System.out.println("viaggio: viuuum");
    }
}

class Nave implements Mezzo {
    public void consegna() {
        System.out.println("consegna: container");
    }
    public void viaggia() {
        System.out.println("viaggio: tuum tuum");
    }
}

abstract class LogisticCreator {

    protected abstract Mezzo creaMezzo();

    public void pianificaConsegna() {
        Mezzo mezzo = creaMezzo();
        mezzo.viaggia();
        mezzo.consegna();
    }
}

class LogisticaMarittima extends LogisticCreator {
    @Override
    protected Mezzo creaMezzo() {
        return new Nave();
    }    
}

class LogisticaStradale extends LogisticCreator {
    @Override
    protected Mezzo creaMezzo() {
        return new Furgone();
    }
}

class FactoryMethod {
    public static void main(String[] args) {
        System.err.println("[Logistica stradale]");
        LogisticCreator lc1 = new LogisticaStradale();
        lc1.pianificaConsegna();
        System.err.println("[Logistica marittima]");
        LogisticCreator lc2 = new LogisticaMarittima();
        lc2.pianificaConsegna();
    }
}


