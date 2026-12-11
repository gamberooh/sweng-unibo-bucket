/**
 * Responsibility chain pattern java implementation
 * scope: employee request for expense reimbursement, there are levels of approvement
 * 100 -> TeamLeader
 * 1000 -> manager
 * 5000 -> Director
 * Approver: abstract handler
 * TeamLeader, Manager, Director: concrete handlers
 * Employee: client 
 */


class RequestNotHandledException extends Exception {

    public RequestNotHandledException(double amount) {
        super("no handler found for this amount: " + amount + "€");
    }
    
}

abstract class Approver {
    private Approver successor;
    private double threshold;

    public Approver(Approver successor, double threshold) {
        this.successor = successor;
        this.threshold = threshold;
    }

    public Approver(double threshold) {
        this(null, threshold);
    }
    
    public Approver getSuccessor() {
        return successor;
    }

    public double getThreshold() {
        return threshold;
    }

    // none of the approvers can redefine this method -> template method
    public final void handleReq(double money) throws RequestNotHandledException {
        if(money <= threshold) {
            approve(money);
        } else if (successor != null) {
            successor.handleReq(money);
        } else {
            throw new RequestNotHandledException(money);
        }
    }

    // approvers can only define their own way to refund
    protected abstract void approve(double money);

}

class TeamLeader extends Approver {
    public TeamLeader(Approver successor) {
        super(successor, 100);
    }

    @Override
    public void approve(double money) {
        System.out.println("[team leader] refunded " + money);
    }
}

class Manager extends Approver {
    public Manager(Approver successor) {
        super(successor, 1000);
    }

    @Override
    public void approve(double money) {
        System.out.println("[manager] refunded " + money);
    }
}
class Director extends Approver {
    public Director() {
        super(5000);
    }
    public Director(Approver successor) {
        
        super(successor, 5000);
    }

    @Override
    public void approve(double money) {
        System.out.println("[director] refunded " + money);
    }
}

class Thief extends Approver {

    private double amount = 0;

    public Thief(Approver successor) {
        super(successor, 10000);
    }
    public Thief() {
        super(10000);
    }

    @Override
    public void approve(double money) {
        amount += money; 
        money = 0;
        System.out.println("[thief] refunded " + money + " and kept " + amount);
    }
}


public class ResponsibilityChain {

    public static void check(double[] requests, Approver chain) {
        for (double amount : requests) {
            try {
                System.out.print("Request " + amount + "€ -> ");
                chain.handleReq(amount);
            } catch (RequestNotHandledException e) {
                System.out.println("REJECTED: " + e.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        Approver chain = new TeamLeader(new Manager(new Director()));
        double[] requests = {50, 450, 3200, 8000};

        check(requests, chain);

        Approver thiefChain = new TeamLeader(new Manager(new Director(new Thief())));
        check(requests, thiefChain);

    }
}
