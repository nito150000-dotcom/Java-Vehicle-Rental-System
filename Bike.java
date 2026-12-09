package projectRentavihicle;

import java.util.Scanner;

public class Bike 
{   
	private String name;
	private String brand;
	private int hp;
	private String color;
	private double pricePerDay;
	private Customer customer;
	private int duration;
	boolean isRent=false;
	
	
	public Bike(String name,String brand,int hpnumber,String color,double price)
	{  
		this.name=name;
		this.brand=brand;
		hp=hpnumber;
	    this.color=color;
	    pricePerDay=price;
	}

	public boolean isRent() {
		return isRent;
	}

	public void setIsRent(boolean isRent) {
		this.isRent = isRent;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}

	public String getColor() {
		return color;
	}

	public String getName() {
		return name;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public double getPricePerDay() {
		return pricePerDay;
	}

	public void setPricePerDay(double pricePerDay) {
		this.pricePerDay = pricePerDay;
	}

	//καταχώρηση μηχανής
	public static Bike registerBike() 
    {
    	Scanner myObj = new Scanner(System.in);
	    System.out.println("Enter the name of the bike: ");
	    String bikeName = myObj.nextLine();
	    System.out.println("Enter the brand of the bike: ");
	    String bikeBrand = myObj.nextLine();
	    System.out.println("Enter the color of the bike: ");
	    String bikeColor = myObj.nextLine();
	    System.out.println("Enter the Hp of the bike: ");
	    int bikeHp=Integer.parseInt( myObj.nextLine());
	    System.out.println("Enter the price of the bike: ");
	    double bikePrice =Double.parseDouble( myObj.nextLine());
	    
	    Bike newBike=new Bike(bikeName,bikeBrand,bikeHp,bikeColor,bikePrice);
	    
	    return newBike;
    }

	//εμφάνιση των στοιχείων της μηχανής
	@Override
	public String toString() {
		//εάν η μηχανή έχει ενοικιαστεί, εμφάνιση και του πελάτη που την ενοικίασε
		if(!this.isRent)
			return "{name=" + name + ", brand=" + brand + ", hp=" + hp + ", color=" + color + ", pricePerDay="+ pricePerDay + "}";
		else
			return "{name=" + name + ", brand=" + brand + ", hp=" + hp + ", color=" + color + ", pricePerDay="+ pricePerDay+", Customer="+customer+", duration="+duration + "}";
	}

}

