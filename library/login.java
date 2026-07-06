package library;
import java.util.ArrayList;
import java.util.Scanner;




public class login {
	ArrayList<book> list = new ArrayList<>();
	Scanner scanner = new Scanner(System.in);
	
	
	  
	

	String pass;
	String user;
	
	login(String user , String password){
		this.pass=password;
		this.user=user;
		bookaccess(user , pass);
		
		
	}

	public void bookaccess(String user , String pass) {
		list.add(new book("Maths", "NCERT", 1999 ,true));
		list.add(new book("Science", "NCERT", 1979 ,true));
		list.add(new book("SST", "NCERT", 1998 ,true));
		list.add(new book("English", "NCERT", 2000 ,true));
		boolean exit=false;
		while(exit==false) {
		System.out.println("Pls Select Our Service");
		System.out.println("1. Find A book");
		System.out.println("2. Issue The Book");
		System.out.println("3. Return The Issued Book");
		System.out.print("Enter Your Choice : ");
		
		
		int choice = scanner.nextInt();
		
		switch(choice) {
		
		case 1 -> {System.out.println("***************");
			for(int i =0 ; i<list.size(); i++) {
				System.out.println(list.get(i));
				System.out.println("The adress of the book is "+i);
				System.out.println("*******************");
				
			}
			
		}
		case 2 -> {System.out.println("***************");
			System.out.print("Enter the Address of book : ");
			int add = scanner.nextInt();
			
			System.out.println("Your selected Book is : "+list.get(add));
			issue(add);
			
			
			
		}
		
		case 3->{System.out.println("***************");
		System.out.print("Enter the Address of book you want to return : ");
		int returnadd = scanner.nextInt();
		System.out.println("Your selected Book is : "+list.get(returnadd));
		returnbook(returnadd);
		
		
		
			
			
		}
		default -> {System.out.println("enter the valid choice");}
		
		
		}
		
		
		
		}
		
		
		
	}
	public void issue(int address) {
		
		try{if (list.get(address).available) {
		System.out.print("For how many days would you like to issue the book : ");
		int day = scanner.nextInt();
		list.get(address).available=false;
		System.out.print("-");
		Thread.sleep(1000);
		System.out.print(" -");
		Thread.sleep(1000);
		System.out.print("  -");
		Thread.sleep(1000);
		System.out.print("   -");
		Thread.sleep(1000);
		System.out.println("    -");
		Thread.sleep(1000);
		System.out.println("Your book is issued succesfully for"+ day+ " days");
		
		
		
		}
		else {
			 System.out.println("This book is not available");
			
		}
		
		
		
	
		}
		catch(Exception e){System.out.println("something went wrong");}


}
	
	
	public void returnbook(int address) {
		try{if (!list.get(address).available) {
			
			
			list.get(address).available=true;
			System.out.print("-");
			Thread.sleep(1000);
			System.out.print(" -");
			Thread.sleep(1000);
			System.out.print("  -");
			Thread.sleep(1000);
			System.out.print("   -");
			Thread.sleep(1000);
			System.out.println("    -");
			Thread.sleep(1000);
			System.out.println("Your book is returned succesfully ");
			
			
			
			}
			else {
				 System.out.println("This book is not issued to anyone");
				
			}
			
			
			
		
			}
			catch(Exception e){System.out.println("something went wrong");}
		
		
	}
}

