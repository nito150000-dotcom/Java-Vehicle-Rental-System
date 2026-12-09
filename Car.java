package projectRentavihicle;

import java.util.Scanner;

public class Car
{
	private String name;
	private String brand;
	private int hp;
	private double pricePerDay;
	private Customer customer ;
	private int duration;
	boolean isRent=false;
	
	public Car(String name,String brand,int hpnumber,double price)
	{
		this.name=name;
		this.brand=brand;
		hp=hpnumber;
		pricePerDay=price;
	}

	public boolean isRent() {
		return isRent;
	}

	public void setIsRent(boolean isRent) {
		this.isRent = isRent;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public double getPricePerDay() {
		return pricePerDay;
	}

	public void setPricePerDay(double pricePerDay) {
		this.pricePerDay = pricePerDay;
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
	
	//καταχώρηση αυτοκινήτου
	public static Car registerCar() 
    {
    	Scanner myObj = new Scanner(System.in);
	    System.out.println("Enter the name of the car: ");
	    String carName = myObj.nextLine();
	    System.out.println("Enter the brand of the car: ");
	    String carBrand = myObj.nextLine();
	    System.out.println("Enter the Hp of the car: ");
	    int carHp=Integer.parseInt( myObj.nextLine());
	    System.out.println("Enter the price of the car: ");
	    double carPrice =Double.parseDouble( myObj.nextLine());
	    
	    Car newCar=new Car(carName,carBrand,carHp,carPrice);
	    
	    return newCar;
    }

	//εμφάνιση των στοιχείων του αυτοκινήτου
	@Override
	public String toString() {
		//εάν το αυτοκίνητο έχει ενοικιαστεί, εμφάνιση και του πελάτη που το ενοικίασε
		if(!this.isRent)
			return "{name=" + name + ", brand=" + brand + ", hp=" + hp + ", pricePerDay=" + pricePerDay + "}";
		else
			return "{name=" + name + ", brand=" + brand + ", hp=" + hp + ", pricePerDay=" + pricePerDay +", Customer="+customer+", duration="+duration+ "}";
	}

}

