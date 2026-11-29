package diningsim;


/**
 * MealsCounter
 * Represents a counter in the dining hall that serves meals.
 * The service time is determined by the specific implementation of this counter.
 * This is the slowest counter in the dining hall, as it has the highest service rate.
 */

public class MealsCounter extends Counter {
    
    public MealsCounter(String counterId) {
        super(counterId, Constants.MEALS);
    }

    @Override
    public int calculateServiceTime(Order order) {
        int quantity = order.getTotalQuantityForCurrentCounter();
        return quantity * Constants.MEALS_RATE;    
    }
    
}
