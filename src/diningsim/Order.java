package diningsim;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List; 
import java.util.Map; 

/**
 * Order
 * Represents an order in the dining hall.
 * Contains a list of menu items.
 * It holds the items with quantities, works out which
 * counters to visit and in what order, and
 * remembers which counter the student is at now.
 */
public class Order {

    private String orderId;
    private Student student;
    private Map<MenuItem, Integer> items; 
    private List<String> counterSequence; 
    private int currentCounterIndex; 
    private int enqueueTime; 

   
    public Order(String orderId, Student student, Map<MenuItem, Integer> items) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        for (int quantity : items.values()) {
            if (quantity < Constants.MIN_QUANTITY || quantity > Constants.MAX_QUANTITY) {
                throw new IllegalArgumentException("Quantity for each item must be between 1 and 10");
            }
        }

        this.orderId = orderId;
        this.student = student;
        this.items = new LinkedHashMap<>(items); 
        this.counterSequence = new ArrayList<>(); 
        this.currentCounterIndex = 0; 
        this.enqueueTime = 0; 

        buildCounterSequence();
    }


    //builds the counter sequence
    public void buildCounterSequence() {
        counterSequence.clear(); 
        for (MenuItem item : items.keySet()) {
            String category = item.getCategory();
            if (!counterSequence.contains(category)) {
                counterSequence.add(category);
            }
        }
    }

    // Returns the counter the student must go to now
    public String getCurrentCounterType() {
        if (isCompleted()) {
            return null;
        }
        return counterSequence.get(currentCounterIndex);
    }

    // Returns only items to be collected at the current counter
    public Map<MenuItem, Integer> getItemsForCurrentCounter() {
        Map<MenuItem, Integer> result = new LinkedHashMap<>();
        String type = getCurrentCounterType();
        if (type == null) {
            return result;
        }

        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            if (entry.getKey().getCategory().equals(type)) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    // Returns how many pieces are collected at the current counter
    public int getTotalQuantityForCurrentCounter() {
        int total = 0;
        for (int quantity : getItemsForCurrentCounter().values()) {
            total = total + quantity;
        }
        return total;
    }

    // Moves the order on to the next visit in its sequence
    public void advanceToNextCounter() {
        if (!isCompleted()) {
            currentCounterIndex = currentCounterIndex + 1;
        }
    }

    public boolean isCompleted() {
        return currentCounterIndex >= counterSequence.size();
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            total = total + entry.getKey().getCostFor(entry.getValue());
        }
        return total;
    }

    public String getOrderId() {
        return orderId;
    }

    public Student getStudent() {
        return student;
    }

    public int getEnqueueTime() {
        return enqueueTime;
    }

    public String getItemsOrdered() {
        StringBuilder text = new StringBuilder();
        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(entry.getValue()).append(" x ").append(entry.getKey().getName());
        }
        return text.toString();
    }

    public void setEnqueueTime(int time) {
        this.enqueueTime = time;
    }
}
