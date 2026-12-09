package projectRentavihicle;

import java.util.Scanner;

public class Employee 
{  
	private String name;
	private String surname;
	private int age ;
	private String code;
	
	
	public Employee(String name, String surname, int age, String code) {
		this.name = name;
		this.surname = surname;
		this.age = age;
		this.code = code;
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
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	//καταχώρηση υπαλλήλου
	public static Employee registerEmployee() 
    {
    	Scanner myObj = new Scanner(System.in);
	    System.out.println("Enter the name of the employee: ");
	    String employeeName = myObj.nextLine();
	    System.out.println("Enter the surname of the employee: ");
	    String employeeSurname = myObj.nextLine();
	    System.out.println("Enter the age of the employee: ");
	    int employeeAge = Integer.parseInt( myObj.nextLine());
	    System.out.println("Enter the code of the employee: ");
	    String employeeCode = myObj.nextLine();
	    
	    Employee newEmployee=new Employee(employeeName,employeeSurname,employeeAge,employeeCode);
	    
	    return newEmployee;
    }

	//εμφάνιση των στοιχείων του υπαλλήλου
	@Override
	public String toString() {
		return "{name=" + name + ", surname=" + surname + ", age=" + age + ", code=" + code + "}";
	}
	
}

