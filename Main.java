package projectRentavihicle;

import java.util.ArrayList;
import java.util.Scanner;

public class Main 
{
	
	
	public static void main(String[] args)
	{
		//μεταβλητή για τη διακοπή του βρόγχου επανάληψης
		boolean todavia=true;
		
		//οι λίστες του πρακτορείου
		ArrayList<Car> cars = new ArrayList<Car>();
		
		ArrayList<Bike> bikes=new ArrayList<Bike>();
		
		ArrayList<Employee> employees=new ArrayList<Employee>();
		
	    ArrayList<Customer> customers= new ArrayList<Customer>();
	    
	    //το πρακτορείο ενοικίασης αυτοκινήτων και μοτοσυκλετών
		Agency axdCars=new Agency(cars,bikes,employees,customers);
	    
		//η διεπαφή με τον χρήστη
	    while(todavia) 
	    {
	    	Scanner input = new Scanner(System.in);
	    	//επιλογή εργασίας
			System.out.println("What do you want to do?Choose a number:"+"\n"+"1.Registration"+"\n"+"2.Rent a vehicle"+"\n"+"3.Deletion"
	    	+"\n"+"4.Print the list"+"\n"+"5.exit");
		    int choice=Integer.parseInt(input.nextLine());
	    	switch (choice) 
		    {
		    	case 1:
		    		//επιλογή αντικειμένου καταχώρησης	
		    		System.out.println("What do you want to register?Choose a number:"+"\n"+"1.Car"+"\n"+"2.Bike"+"\n"+"3.Employee"+"\n"+"4.Customer");
		    		int regi=Integer.parseInt(input.nextLine());
		    		switch (regi) 
				    {
					    case 1:
					      axdCars.addCar(Car.registerCar());
					      axdCars.printCars();
					      break;
					    case 2:
					      axdCars.addBike(Bike.registerBike());
					      axdCars.printBikes();
					      break;
					    case 3:
					      axdCars.addEmployee(Employee.registerEmployee());
					      axdCars.printEmployees();
					      break;
					    case 4:
					      axdCars.addCustomer(Customer.registerCustomer());
					      axdCars.printCustomers();
					      break;
					    }
		    		break;
			    case 2:
			    	//επιλογή οχήματος ενοικίασης
			    	System.out.println("What do you want to rent?Choose a number:"+"\n"+"1.Car"+"\n"+"2.Bike");
			    	int rent=Integer.parseInt(input.nextLine());
			    	switch (rent) 
				    {
					    case 1:
					      axdCars.rentCar();
					      axdCars.printCars();
					      break;
					    case 2:
					      axdCars.rentBike();
					      axdCars.printBikes();
					      break;
				    }
			    	break;
			    case 3:
			    	//επιλογή αντικειμένου προς διαγραφή
			    	System.out.println("What do you want to delete?Choose a number:"+"\n"+"1.Car"+"\n"+"2.Bike"+"\n"+"3.Employee"+"\n"+"4.Customer");
			    	int dele=Integer.parseInt(input.nextLine());
			    	switch (dele) 
				    {
					    case 1:
					    	axdCars.printCars();
					    	System.out.println("What is the name of the car that you want to delete?");
					    	String cname=input.nextLine();
					    	axdCars.deleteCar(cname);;
						    axdCars.printCars();    
					      break;
					    case 2:
					    	axdCars.printBikes();
					    	System.out.println("What is the name of the bike that you want to delete?");
					    	String bname=input.nextLine();
					    	axdCars.deleteBike(bname);
					    	axdCars.printBikes();
					      break;
					    case 3:
					    	axdCars.printEmployees();
					    	System.out.println("What is the code of the employee that you want to delete?");
					    	String code=input.nextLine();
					    	axdCars.deleteEmployee(code);
					    	axdCars.printEmployees();
					      break;
					    case 4:
					    	axdCars.printCustomers();
					    	System.out.println("What is the licence of the customer that you want to delete?");
					    	String licence=input.nextLine();
					    	axdCars.deleteCustomer(licence);
					    	axdCars.printCustomers();
					      break;
				    }
			    	break;
			    case 4:
			    	//επιλογή λίστας προς εμφάνιση
			    	System.out.println("Which list do you want to print?Choose a number:"+"\n"+"1.Car"+"\n"+"2.Bike"+"\n"+"3.Employee"+"\n"+"4.Customer");
			    	int prin=Integer.parseInt(input.nextLine());
			    	switch (prin) 
				    {
					    case 1:
					    	axdCars.printCars();     
					    	break;
					    case 2:
					    	axdCars.printBikes();
					    	break;
					    case 3:
					    	axdCars.printEmployees();
					    	break;
					    case 4:
					    	axdCars.printCustomers();
					    	break;
				    }
			      	break;
			    case 5:
			    	//έξοδος από την εφαρμογή
				    todavia=false;
				    System.out.println("You have exit the application");
				    break;
		    }
	    }
	    
	}
}

