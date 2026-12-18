
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: An enumeration class that houses a day and its respective discount (% off)
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

//Each day has a specific discount rate associated with it.
//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {
    MONDAY(0.10), 
    // Student Code
    TUESDAY(0.1),
    WEDNESDAY(0.1),
    THURSDAY(0.1),
    FRIDAY(0.1),
    SATURDAY(0.0),
    
    SUNDAY(0.0);
	

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
}

