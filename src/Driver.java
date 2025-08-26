import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Driver {
	
	static ArrayList<Employee> Employees=new ArrayList<>();
	static Scanner sc=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.println("==========Welcome==========");
		int choice2;
		do
		{
			System.out.println("Press 1 to create or add employee");
			
			System.out.println("Press 2 to display the details of all employee");
			System.out.println("Press 3 to search the employee by name");
			System.out.println("Press 4 to delete an employee based on eid");
			System.out.println("Press 5 to display the details of employee by consideringsal in asc order");
			System.out.println("Press 6 to exit");
			
			int choice1=sc.nextInt();
			
			if(choice1==1)
			addEmp();
			else if(choice1==2)
				displayEmp();
				else if(choice1==3)
					searchEmp();
					else if(choice1==4)
						deleteEmp();
						else if(choice1==5)
							ascsal();
							else if(choice1==6)
							{
								System.out.println("============Thank You============");
								return;
							}
							else
								System.out.println("Invalid choice");
			
			System.out.println("Press 1 to countinue");
			System.out.println("Press any other number to exit");
			
		 choice2=sc.nextInt();	
			
		}while(choice2==1);
			
		System.out.println("============Thank You============");
	}

	private static void deleteEmp() {
		System.out.println("Enter the eid you want to delete");
		int eid=sc.nextInt();
		boolean flag=false;
		
		for(Employee e:Employees)
		{
		
		if(eid==e.getEid())
		{
			System.out.println(Employees.remove(e));
			
			System.out.println("==========Detalis Removed===============");
			flag=true;
			break;
		}
		
			
		}
		
		if(flag==false)
		{
			System.out.println(eid + " eid is invalid");
		}
		
	}
	
	private static void ascsal() {
		
		System.out.println("Details based on ascending salary");
		ArrayList<Employee> temp=new ArrayList<>();
		
		temp.addAll(Employees);
		
		Collections.sort(temp);
		Collections.reverse(temp);
		for(Employee e:temp)
		{
			System.out.println("Name :"+e.getName());
			System.out.println("eid :"+e.getEid());
			System.out.println("Sal :"+e.getSal());
			System.out.println("=========================");
		}
	}


	private static void searchEmp() {
		System.out.println("Enter the name you want to search");
		sc.nextLine();
		String name=sc.nextLine();
		boolean flag=false;
		
		for(Employee e: Employees)
		{
		
		if((e.getName()).equalsIgnoreCase(name))
		{
			System.out.println("Name :"+e.getName());
			System.out.println("eid :"+e.getEid());
			System.out.println("Sal :"+e.getSal());
			System.out.println("=========================");
			flag=true;
		}
		
			
		}
		
		if(flag==false)
		{
			System.out.println(name+ " is not present");
		}
		
		
		
	}


	private static void displayEmp() {
		System.out.println("===========Details of Employees===========");
		for(Employee e:Employees)
		{
			System.out.println("Name :"+e.getName());
			System.out.println("eid :"+e.getEid());
			System.out.println("Sal :"+e.getSal());
			System.out.println("=========================");
		}
		
	}


	private static void addEmp() {
		sc.nextLine();
		System.out.println("Enter the name : ");
		String name = sc.nextLine();
		System.out.println("Enter the eid : ");
		int eid = sc.nextInt();

		System.out.println("Enter the sal : ");
		double sal = sc.nextDouble();
		
		

		Employees.add(new Employee(name, eid, sal));
		
		System.out.println("===========Employee added===========");

	}

}
