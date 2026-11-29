package diningsim;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * QueueManager
 * Manages the queues for the dining hall counters.
 * It owns the three counters, sends a new order to its first counter,
 * and moves a student on to the next counter after each visit.
 */
public class QueueManager {

    private Map<String, Counter> counters = new LinkedHashMap<>();

    public QueueManager() {
        counters.put(Constants.MEALS, new MealsCounter("CTR-MEALS"));
        counters.put(Constants.DRINKS, new DrinksCounter("CTR-DRINKS"));
        counters.put(Constants.PASTRIES, new PastriesCounter("CTR-PASTRIES"));
    }

    public Counter getCounter(String type) {
        return counters.get(type);
    }

    public void routeOrder(Order order, int currentTime) {
        String type = order.getCurrentCounterType();
        Counter counter = getCounter(type);
        counter.enqueueOrder(order, currentTime);
    }

    public boolean moveToNextCounter(Order order, int currentTime) {
        order.advanceToNextCounter();
        if (order.isCompleted()) {
            return false;
        }
        routeOrder(order, currentTime);
        return true;
    }

    public List<Counter> getAllCounters() {
        return new ArrayList<>(counters.values());
    }

    public int getQueueLength(String type) {
        return getCounter(type).getQueueLength();
    }

    public double getOverallAverageWaitingTime() {
        int totalWait = 0;
        int totalVisits = 0;

        for (Counter counter : counters.values()) {
            totalWait += counter.getTotalWaitingTime();
            totalVisits += counter.getVisitsStarted();
        }

        if (totalVisits == 0) {
            return 0.0;
        }
        return (double) totalWait / totalVisits;
    }
}
