package diningsim;

/**
 * Constants
 * A class to hold shared constant values for the dining hall queue simulation.
 */
public class Constants {
    public static final String MEALS = "Meals";
    public static final String DRINKS = "Drinks";
    public static final String PASTRIES = "Pastries";

    public static final String[] CATEGORIES = { MEALS, DRINKS, PASTRIES }; 

    //How long a minute lasts on the screen in miliseconds.
    public static final int TICK_MILLIS = 1000;

    public static final int MEALS_RATE = 5;
    public static final int DRINKS_RATE = 1;
    public static final int PASTRIES_RATE = 2;
    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 10;  

    public static final String STUDENT_ID_PREFIX = "STU-";
    public static final int STUDENT_ID_DIGITS = 8;
}
