package library;
import java.util.ArrayList;


public class Register {
	public String id;
	public String Password;
	public ArrayList<String> mail = new ArrayList<>();
	public ArrayList<String> password = new ArrayList<>();
	
	Register(){}

	
	Register(String EmailID , String Password){
		
		this.id=EmailID;
		this.Password=Password;
		
		
		
		
		
		
		
		
		
	}
	
	public void register(String id , String Password) {
		
		mail.add(id);
		password.add(Password);
		
		System.out.println("User Created Sucesfully");
		

		
		
		
		
	}
	
	public boolean database(String username , String Password) {
		
		boolean legit=false;
		
		for(int i = 0 ; i<mail.size() ; i++) {
			
			String checkuser =mail.get(i);
			String checkpass = password.get(i);
			
			boolean user = checkuser.equals(username);
			boolean pwd = checkpass.equals(Password);
			
			if(user&&pwd==true) {
				System.out.println("User found");
				legit = true;
				break;
				
			}
			else {
				System.out.println("User not found");
				legit = false;
			}
			
			
			
		}
		return legit;
		
		
		
	}
	

}
