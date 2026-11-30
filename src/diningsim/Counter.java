package diningsim;

import java.util.LinkedList;
import java.util.Queue;
/**
 * Counter
 * Represents a counter in the dining hall.
 * What every counter has in common: a first-in first-out queue, serving one
 * student at a time, and wait statistics. 
 * The only thing left open is how long service takes.
 * Each subclass answers that its own way
 */


public abstract class Counter{
 protected String counterId;
    protected String type;

    private Queue<Order> waitingQueue = new LinkedList<>();
    private Order currentOrder;
    private int minutesLeft;
    private int totalWaitingTime;
    private int visitsStarted;
    private int visitsCompleted;

    protected Counter(String counterId, String type) {
        this.counterId = counterId;
        this.type = type;
    }

    public void enqueueOrder(Order order, int currentTime) {
        order.setEnqueueTime(currentTime);
        waitingQueue.add(order);
    }

    public Order serveNextOrder(int currentTime) {
        if (currentOrder != null || waitingQueue.isEmpty()) {
            return null;
        }

        Order next = waitingQueue.poll();
        int waited = currentTime - next.getEnqueueTime();
        totalWaitingTime += waited;
        visitsStarted++;
        minutesLeft = calculateServiceTime(next);
        currentOrder = next;

        return next;
    }

    public Order workOneMinute() {
        if (currentOrder == null) {
            return null;
        }

        minutesLeft--;

        if (minutesLeft <= 0) {
            Order finished = currentOrder;
            currentOrder = null;
            visitsCompleted++;
            return finished;
        }

        return null;
    }

    public abstract int calculateServiceTime(Order order);

    public int getQueueLength() {
        return waitingQueue.size();
    }

    public boolean isBusy() {
        return currentOrder != null;
    }

    public double calculateAverageWaitingTime() {
        if (visitsStarted == 0) {
            return 0.0;
        }
        return (double) totalWaitingTime / visitsStarted;
    }

    public int getTotalWaitingTime() {
        return totalWaitingTime;
    }

    public int getVisitsStarted() {
        return visitsStarted;
    }

    public int getVisitsCompleted() {
        return visitsCompleted;
    }

    public String getCounterId() {
        return counterId;
    }

    public String getType() {
        return type;
    }
}
