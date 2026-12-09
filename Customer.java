package projectRentavihicle;

import java.util.Scanner;

public class Customer {

	 private String name;
	 private String surname;
	 private int age;
	 private String licence;
	 private String nameOfVehicle;
	 

	public Customer(String name,String surname,int age,String licence)
	 {
		  this.name=name;
	      this.surname=surname;
	      this.age=age;
	      this.licence=licence;	
	 }
		
	public String getName() {
		return name;
	}
		
	public void setName(String name) {
		this.name = name;
	}
	
	public String getSurname() {
		return surname;
	}
	
	public void setSurname(String surname) {
		this.surname = surname;
	}
		
	public int getAge() {
		return age;
	}
		
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getLicence() {
		return licence;
	}
	
	public void setLicence(String licence) {
		this.licence = licence;
	}
	
	public String getNameOfVehicle() {
		return nameOfVehicle;
	}

	public void setNameOfVehicle(String nameOfVehicle) {
		this.nameOfVehicle = nameOfVehicle;
	}

	//καταχώρηση πελάτη
	public static Customer registerCustomer()
	{
    	Scanner myObj = new Scanner(System.in);
	    System.out.println("Enter the name of the customer: ");
	    String customerName = myObj.nextLine();
	    System.out.println("Enter the surname of the customer: ");
	    String customerSurname = myObj.nextLine();
	    System.out.println("Enter the age of the customer: ");
	    int customerAge = Integer.parseInt( myObj.nextLine());
	    System.out.println("Enter the licence of the customer: ");
	    String customerLicence = myObj.nextLine();
	    
	    Customer newCustomer=new Customer(customerName,customerSurname,customerAge,customerLicence);
	    
	    return newCustomer;
    }

	//εμφάνιση τωων στοιχείων του πελάτη
	@Override
	public String toString() {
		if(this.getNameOfVehicle()!=null)
			return "{name=" + name + ", surname=" + surname + ", age=" + age + ", licence=" + licence+ ", nameOfVehicle=" + nameOfVehicle + "}";
		else
			return "{name=" + name + ", surname=" + surname + ", age=" + age + ", licence=" + licence+ "}";
	}
	
}
