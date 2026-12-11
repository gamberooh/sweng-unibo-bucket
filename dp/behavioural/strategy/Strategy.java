/**
 * Simple java Stragy pattern implementation
 * Scope: calculate GPS itinerary from A to B
 * Navigator: entity
 * 
 */

class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

abstract class ItineraryStrategy {
    abstract void calculateItinerary(Point a, Point b);
}

class Navigator {

    private Point start;
    private Point arrive;
    private ItineraryStrategy strategy;

    public Navigator(Point start, Point arrive) {
        this.start = start;
        this.arrive = arrive;
    }

    public Navigator(Point start, Point arrive, ItineraryStrategy defaultStrategy) {
        this.start = start;
        this.arrive = arrive;
        this.strategy = defaultStrategy;
    }

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getArrive() {
        return arrive;
    }

    public void setArrive(Point arrive) {
        this.arrive = arrive;
    }

    public void setStrategy(ItineraryStrategy strategy) {
        this.strategy = strategy;
    }

    public void navigate() {
        if (strategy == null) {
            System.err.println("no strategy found...");
        }
        strategy.calculateItinerary(start, arrive);
    }

    // First strategy
    public static class SpeedItinerary extends ItineraryStrategy{
        @Override
        public void calculateItinerary(Point a, Point b) {
            double distance = Math.hypot(b.getX() - a.getX(), b.getY() - a.getY());
            System.out.printf("[speed strategy] Da %s a %s -> Distanza diretta: %.2f km%n", a, b, distance);
        }
    }

    // Second strategy
    public static class ManhattanItinerary extends ItineraryStrategy {
        @Override
        public void calculateItinerary(Point a, Point b) {
            int manhattan = Math.abs(b.getX() - a.getX()) + Math.abs(b.getY() - a.getY());
            System.out.printf("[panoramic strategy] Da %s a %s -> Distanza stimata: %d km%n", a, b, manhattan);
        }
    }

    
}

class Strategy {
    public static void main(String[] args) {
        Point home = new Point(0, 3);
        Point work = new Point(3, 4);

        Navigator nav = new Navigator(home, work);
        nav.setStrategy(new Navigator.SpeedItinerary());  
        nav.navigate();

        nav.setStrategy(new Navigator.ManhattanItinerary());
        nav.navigate();

        nav.setStrategy(new ItineraryStrategy() {
            @Override
            void calculateItinerary(Point a, Point b) {
                System.out.println("[strategy on the fly] travelliiin'" + a + " ->" + b);
            }
        });
        nav.navigate();
    }
}