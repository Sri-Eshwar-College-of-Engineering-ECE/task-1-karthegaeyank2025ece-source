import java.util.Scanner;
public class Employee {
	int empid;
	String name;
	float salary;
	static int count=0;
	Employee(int emp,String n,float b)
	{
		this.empid=emp;
		this.name=n;
		this.salary=b;
		count++;
	}
	void display()
	{
		System.out.println("Emy id:"+empid);
		System.out.println("Name:"+name);
		System.out.println("Salary:"+salary);
	}
	static void  displayCount()
	{
		System.out.println("Total count:"+count);
	}
	
	public static void main(String[] args)
	{
		Employee emp1=new Employee(1,"Karthi",25000.00f);
		Employee emp2=new Employee(2,"Saravana",100000.00f);
		Employee emp3=new Employee(3,"Vijay",10000.00f);
		emp1.display();
		emp2.display();
		emp3.display();
		displayCount();
		
	}

}
