/* Builder:
 * Object construction is outsourced to a builder.
 *
 * <h1> GoF Builder pattern </h1>
 * <img src="https://www.gofpattern.com/creational/patterns/images/builder1.gif" alt="Builder pattern UML">
 * <p> Builder's Director will be a nested class, named Barista.</p>
 * <p>The AbstractBuilder is <code>BeverageTools</code>.</p>
 * <p> A ConcreteBuilder will be TypeTools, it will produce a Type, e.g. <code>CappuccinoBarista</code> will produce a <code>Cappuccino</code>.</p>
 */

class Beverage {
    final private String base, second, flavoring, topping;
    private Beverage(String base, String second, String flavoring, String topping){
        this.base = base;
        this.second = second;
        this.flavoring = flavoring;
        this.topping = topping;
    }

    public void sip(){
        System.out.println("Slurp!");
    }

    static class Barista { // Director
        public static Beverage build(BeverageTools b){
            // The making of a bevarage is complex! But generally there is a common pattern.
            // We can only use the interface exposed by the Beverage Tools.
            // The type of Beverage is determined by the tools (We could inverse this with a dispatcher).

            // 1. Fetch ingredients
            // 2. Make the thing
            return b.addBase()
                    .addSecondLiquid()
                    .addFlavoring()
                    .addTopping()
                    .serve(); // and 3. Serve!
        }
    }
    static abstract class BeverageTools { // Abstract Builder
        private Beverage product;
        public abstract BeverageTools addBase();
        public abstract BeverageTools addSecondLiquid();
        public abstract BeverageTools addFlavoring();
        public abstract BeverageTools addTopping();
        public abstract Beverage serve();
    }

    static class CappuccinoTools extends BeverageTools{
        public CappuccinoTools(){}

        @Override
        public Beverage.BeverageTools addBase() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'addBase'");
        }

        @Override
        public Beverage.BeverageTools addSecondLiquid() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'addSecondLiquid'");
        }

        @Override
        public Beverage.BeverageTools addFlavoring() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'addFlavoring'");
        }

        @Override
        public Beverage.BeverageTools addTopping() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'addTopping'");
        }

        @Override
        public Beverage serve() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'serve'");
        }

    }
}

public class Builder {
    public static void main(String[] args) {
        Beverage b = Beverage.Barista.build(new Beverage.CappuccinoTools());
        b.sip();
    };
}
