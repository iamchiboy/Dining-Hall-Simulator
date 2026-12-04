package diningsim;

/**
 * DrinksCounter
 * Represents a counter in the dining hall that serves drinks.
 * This is the fastest counter in the dining hall, as it has the lowest service rate.
 */

public class DrinksCounter extends Counter{
    
    public DrinksCounter(String counterId) {
        super(counterId, Constants.DRINKS);
    }

    @Override
    public int calculateServiceTime(Order order) {
        int quantity = order.getTotalQuantityForCurrentCounter();
        return quantity * Constants.DRINKS_RATE;    

    }
}
