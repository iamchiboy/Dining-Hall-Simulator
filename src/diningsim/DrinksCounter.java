package diningsim;


/**
 * DrinksCounter
 * Represents a counter in the dining hall that serves drinks.
 * The service time is determined by the specific implementation of this counter.
 * This is the fastest counter in the dining hall, as it has the lowest service rate.
 */

public class DrinksCounter extends Counter{
    
    public DrinksCounter(String counterId) {
        super(counterId, Constants.DRINKS);
    }

    @Override
    public int calculateServiceTime(Order order) {
        // Service time for drinks is 1 minute per item
        int quantity = order.getTotalQuantityForCurrentCounter();
        return quantity * Constants.DRINKS_RATE;    

    }
}
