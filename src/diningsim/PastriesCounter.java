package diningsim;


/**
 * PastriesCounter
 * Represents a counter in the dining hall that serves pastries.
 * The service time is determined by the specific implementation of this counter.
 * This is the medium speed counter in the dining hall, as it has a medium service rate.
 */

public class PastriesCounter extends Counter {
    
    public PastriesCounter(String counterId) {
        super(counterId, Constants.PASTRIES);
    }

    @Override
    public int calculateServiceTime(Order order) {
        int quantity = order.getTotalQuantityForCurrentCounter();
        return quantity * Constants.PASTRIES_RATE;    
    }
}
