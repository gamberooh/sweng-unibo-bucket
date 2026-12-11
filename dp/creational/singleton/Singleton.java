class PrintSpooler {
    enum State {
        STOP,
        READY,
        BUSY, 
        PRINTING
    }
    private State state = State.STOP;
    private static PrintSpooler instance;

    private PrintSpooler() {
        this.setState(State.READY);
    }

    public static PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
        System.out.println("Current state: " + this.state);
    }

    public void addFile() {
        setState(State.BUSY);
        System.out.println("[File added]");
    }

    public void removeFile() {
        setState(State.READY);
        System.out.println("[File removed]");
    }
    
    public void printFile() {
        setState(State.PRINTING);
        System.out.println("[File printed]");
        setState(State.READY);
    }

    public void stopPrinter() {
        setState(State.STOP);
        System.out.println("[File printed]");
    }
}

class Singleton {
    public static void main(String[] args) {
        // Primo accesso: crea l'istanza e la porta in READY
        PrintSpooler adminSpooler = PrintSpooler.getInstance();
        adminSpooler.addFile();
        adminSpooler.printFile();

        System.out.println();

        // Secondo accesso: recupera la stessa identica istanza
        PrintSpooler salesSpooler = PrintSpooler.getInstance();
        System.out.println("Stessa istanza in memoria? " + ((adminSpooler == salesSpooler) ? "yes" : "no"));

        salesSpooler.addFile();
        salesSpooler.removeFile();
        salesSpooler.stopPrinter();
    }
}