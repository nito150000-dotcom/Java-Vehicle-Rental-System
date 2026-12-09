package projectRentavihicle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class Agency
{
	//οι λίστες που θα διαχειρίζεται το πρακτορείο
	ArrayList<Car> cars = new ArrayList<Car>();
	
	ArrayList<Bike> bikes=new ArrayList<Bike>();
	
	ArrayList<Employee> employees=new ArrayList<Employee>();
	
    ArrayList<Customer> customers= new ArrayList<Customer>();
   

	public Agency(ArrayList<Car> cars, ArrayList<Bike> bikes, ArrayList<Employee> employees, ArrayList<Customer> customers) {
		this.cars = cars;
		this.bikes = bikes;
		this.employees = employees;
		this.customers = customers;
	}

	public ArrayList<Car> getCars() {
		return cars;
	}

	public void addCar(Car car) {
		cars.add(car);
	}
	
	//διαγραφή αυτοκινήτου από την λίστα
	public void deleteCar(String name) {
		Iterator<Car> itr = cars.iterator();            
		while(itr.hasNext()){
		    Car auto = itr.next();
		    if(auto.getName().equals(name)){
		        itr.remove();
		    }
		}
	}
	

	public ArrayList<Bike> getBikes() {
		return bikes;
	}

	public void addBike(Bike bike) {
		bikes.add(bike);
	}
	
	//διαγραφή μηχανής από την λίστα
	public void deleteBike(String name) {
		Iterator<Bike> itr = bikes.iterator();            
		while(itr.hasNext()){
		    Bike auto = itr.next();
		    if(auto.getName().equals(name)){
		        itr.remove();
		    }
		}
	}

	public ArrayList<Employee> getEmployees() {
		return employees;
	}

	public void addEmployee(Employee employee) {
		employees.add(employee);
	}
	
	//διαγραφή υπαλλήλου από την λίστα
	public void deleteEmployee(String code) {
		Iterator<Employee> itr = employees.iterator();            
		while(itr.hasNext()){
		    Employee auto = itr.next();
		    if(auto.getCode().equals(code)){
		        itr.remove();
		    }
		}
	}

	public ArrayList<Customer> getCustomers() {
		return customers;
	}

	public void addCustomer(Customer customer) {
		customers.add(customer);
	}
	
	//διαγραφή πελάτη από την λίστα
	public void deleteCustomer(String licence) {
		Iterator<Customer> itr = customers.iterator();            
		while(itr.hasNext()){
		    Customer auto = itr.next();
		    if(auto.getLicence().equals(licence)){
		        itr.remove();
		    }
		}
	}
	
	//μέθοδοι εμφανίσης των λιστών 
	public void printCars() 
	{
		for(Car car:this.cars)
			System.out.println(car+", ");
	}
	
	public void printBikes() 
	{
		for(Bike bike:this.bikes)
			System.out.println(bike+", ");
	}
	
	public void printCustomers() 
	{
		for(Customer customer:this.customers)
			System.out.println(customer+", ");
	}

	public void printEmployees() 
	{
		for(Employee employee:this.employees)
			System.out.println(employee+", ");
	}
	
	//ενοικίαση αυτοκινήτου
	public void rentCar() 
	{
		this.printCustomers();
		Scanner myObj = new Scanner(System.in);
		//εύρεση πελάτη που κάνει την ενοικίαση
		System.out.println("Enter the licence of the customer: ");
	    String cusLicence = myObj.nextLine();
	    System.out.println("Enter the number of the days of the rental: ");
	    int cusDuration=Integer.parseInt( myObj.nextLine());
	    for(Customer pelatis:customers) {
	    	if(pelatis.getLicence().equals(cusLicence)) {    		
	    		this.printCars();
	    		//εύρεση αυτοκινήτου που ενοικάζεται
			    System.out.println("Enter the name of the car: ");
			    String carName = myObj.nextLine();
			    //ενημέρωση ότι ο πελάτης έχει χρεωθεί το αυτοκίνητο
			    pelatis.setNameOfVehicle(carName);
			    for(Car auto:cars) {
			    	if(auto.getName().equals(carName)) {
			    		//ενημέρωση ποιος πελάτης έκανε την ενοικίαση και για πόσο διάστημα
			    		auto.setCustomer(pelatis);
						auto.setDuration(cusDuration);
						auto.setIsRent(true); 
			    	}
			    }
	    	}
	    }
	}
	
	//ενοικίαση μηχανής
	public void rentBike() 
	{
		this.printCustomers();
		Scanner myObj = new Scanner(System.in);
		//εύρεση πελάτη που κάνει την ενοικίαση
		System.out.println("Enter the licence of the customer: ");
	    String cusLicence = myObj.nextLine();
	    System.out.println("Enter the number of the days of the rental: ");
	    int cusDuration=Integer.parseInt( myObj.nextLine());
	    for(Customer pelatis:customers) {
	    	if(pelatis.getLicence().equals(cusLicence)) {    		
	    		this.printBikes();
	    		//εύρεση μηχανής που ενοικάζεται
			    System.out.println("Enter the name of the bike: ");
			    String bikeName = myObj.nextLine();
			  //ενημέρωση ότι ο πελάτης έχει χρεωθεί τη μηχανή
			    pelatis.setNameOfVehicle(bikeName);
			    for(Bike auto:bikes) {
			    	if(auto.getName().equals(bikeName)) {
			    		//ενημέρωση ποιος πελάτης έκανε την ενοικίαση και για πόσο διάστημα
			    		auto.setCustomer(pelatis);
						auto.setDuration(cusDuration);
						auto.setIsRent(true); 
			    	}
			    }
	    	}
	    }
	}
	
	//εμφάνιση των λιστών με τα αυτοκίνητα,τα μηχανάκια,τους πελάτες και τους υπαλλήλους του πρακτορείου
	@Override
	public String toString() {
		return "The list of the cars:" + cars +"\n"+ ", The list of the bikes:" + bikes +"\n"+ ", The list of the employees:" + employees + "\n"+", "
				+ "The list of the customers:" + customers;
	}
	 
}

