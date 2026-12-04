package diningsim;

import java.util.ArrayList;
import java.util.List;
/**
 * SampleData
 * This class is intended to provide sample data for the dining hall simulation.
 * Menu items and student orders
 */
public class SampleData {

     public static List<MenuItem> createMenu() {
        List<MenuItem> list = new ArrayList<>();
        list.add(new MenuItem("M01", "Jollof Rice", 25.00, Constants.MEALS));
        list.add(new MenuItem("M02", "Waakye", 22.00, Constants.MEALS));
        list.add(new MenuItem("M03", "Fried Rice & Chicken", 30.00, Constants.MEALS));
        list.add(new MenuItem("M04", "Banku & Tilapia", 35.00, Constants.MEALS));
        list.add(new MenuItem("M05", "Water", 3.00, Constants.DRINKS));
        list.add(new MenuItem("M06", "Sobolo", 8.00, Constants.DRINKS));
        list.add(new MenuItem("M07", "Fruit Juice", 10.00, Constants.DRINKS));
        list.add(new MenuItem("M08", "Lemonade", 8.00, Constants.DRINKS));
        list.add(new MenuItem("M09", "Meat Pie", 12.00, Constants.PASTRIES));
        list.add(new MenuItem("M10", "Doughnut", 5.00, Constants.PASTRIES));
        list.add(new MenuItem("M11", "Sausage Roll", 8.00, Constants.PASTRIES));
        list.add(new MenuItem("M12", "Chicken Pie", 14.00, Constants.PASTRIES));

        return list;
    }


}
