
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Acrobatic class is a class that extends Person, so we can add acrobatics to our circus
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    @Override
    public String toString() {
    	return String.format("%s (%d y/o) - %d years worked as a(n) %s", getName(), getAge(), getYearsWorked(), job);     
    }   
  
}
