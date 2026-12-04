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


     public static final String[][] ORDERS = {
        {"Kofi Mensah",     "STU-10000001", "M09:1", "M01:1"},           
        {"Ama Owusu",       "STU-10000002", "M05:2"},                    
        {"Kwame Boateng",   "STU-10000003", "M01:2", "M06:1"},           
        {"Esi Asante",      "STU-10000004", "M10:3"},                    
        {"Yaw Darko",       "STU-10000005", "M02:1"},                    
        {"Abena Frimpong",  "STU-10000006", "M05:1", "M09:2", "M04:1"},
        {"Kojo Mensah",     "STU-10000007", "M03:1", "M07:1"},           
        {"Akosua Owusu",    "STU-10000008", "M08:2"},                    
        {"Kwabena Boateng", "STU-10000009", "M04:2", "M06:1"},           
        {"Efia Asante",     "STU-10000010", "M11:3"},                    
        {"Kwesi Appiah",    "STU-10000011", "M02:2"},                    
        {"Adwoa Osei",      "STU-10000012", "M05:2", "M09:1", "M01:1"},
        {"Nana Agyeman",    "STU-10000013", "M12:1", "M01:1"},           
        {"Afia Sarpong",    "STU-10000014", "M05:1"},                    
        {"Kwadwo Baffour",  "STU-10000015", "M01:1", "M06:2"},           
        {"Aba Tetteh",      "STU-10000016", "M10:2"},                    
        {"Fiifi Quansah",   "STU-10000017", "M02:3"}, 
        {"Maame Gyasi",     "STU-10000018", "M05:1", "M09:1", "M04:2"},
        {"Yoofi Annan",     "STU-10000019", "M03:2", "M07:1"},           
        {"Araba Essien",    "STU-10000020", "M08:1"},                    
        {"Paa Kwesi Nkrumah","STU-10000021","M04:1", "M06:2"},           
        {"Nana Ama Ofori",  "STU-10000022", "M11:2"},                    
        {"Kwaku Acheampong","STU-10000023", "M02:1"},                    
        {"Akua Antwi",      "STU-10000024", "M05:3", "M09:2", "M01:1"},
        {"Selorm Dzokoto",  "STU-10000025", "M12:2", "M01:1"},           
        {"Dzifa Agbeko",    "STU-10000026", "M05:2"},                    
        {"Edem Kpeglo",     "STU-10000027", "M01:3", "M06:1"},           
        {"Sena Dogbe",      "STU-10000028", "M10:1"},                    
        {"Nii Lantei Lamptey","STU-10000029","M02:2"},                    
        {"Naa Korkor Mensah","STU-10000030","M05:1", "M09:3", "M04:1"}                   
    };


}
