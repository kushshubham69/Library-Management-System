package library;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		boolean working = true;
		Scanner scanner = new Scanner(System.in);
		Register register = new Register();
		
		while (working==true) 
		{
			System.out.println("******************************");
			System.out.println("* Welcome to Central Library *");
			System.out.println("******************************");
			System.out.println("*     Enter Your choice      *");
			System.out.println("*          0-> Exit          *");
			System.out.println("*   1-> New User Register    *");
			System.out.println("*        2-> Login           *");
			System.out.println("******************************");
		
			int choice = scanner.nextInt();
		
			switch (choice) 
			{
		
				case 0 -> {System.out.println("You exit , have a nice day");
					working = false;
					}
				case 1 -> {System.out.println("Please Enter The Following Details");
							System.out.print("Enter you Email Id : ");
							String Email = scanner.next();
							System.out.print("Enter your Password : ");
							String Password = scanner.next();
							
							new Register(Email , Password);
							register.register(Email, Password);

					}
		
				case 2 -> {System.out.println("Login Your Old Account");
							System.out.print("enter your Email id : ");
							String Loginuser= scanner.next();
							System.out.print("enter your Password : ");
							String LoginPass = scanner.next();
							
							
							boolean legit = register.database(Loginuser, LoginPass);
							if(legit ==true) {
								String safeuser=Loginuser;
								String safepass=LoginPass;
								
								login login = new login(safeuser,safepass);
							}
							
				
				}
				
				default -> {System.out.println("Please enter a valid choice");}
		
		
		
			}
		
		

		

		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
			
	scanner.close();		
		
	}}


