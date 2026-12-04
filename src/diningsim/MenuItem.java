package diningsim;
/**
 * MenuItem
 * Represents a menu item in the dining hall.
 * ID, name, price and category
 */
public class MenuItem {
    
  private String itemId;     
  private String name;      
  private double price;      
  private String category; 
  
  
    public MenuItem(String itemId, String name, double price, String category) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.category = category;
    }
   
    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    
   public double getCostFor(int quantity) {
        return price * quantity;
    } 

    @Override 
    public String toString() {
        return name + " (" + category + ")";
    }
    }

