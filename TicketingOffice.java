
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: the TicketingOffice class represents a ticketing office in our circus, which is a type of building
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */


public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    @Override
    public void setSize(double length, double width) {
    	this.length = length;
    	this.width = width;
    }

    @Override
	public double getLength() {
    	return length;
    }

    @Override
	public double getWidth() {
    	return width;
    }
    
    @Override
	public void setColor(String color) {
    	this.color = color;
    }

    @Override
	public String getColor() {
    	return color;
    }

    @Override
	public void setBuildingType(String type) {
    	buildingType = type;
    }

    @Override
	public String getBuildingType() {
    	return buildingType;
    }
    
    @Override
	public String toString() {
    	return String.format("%s (%s) - %.2f' x %.2f'", buildingType, color, length, width);
    }
}
