package library;

public class book {
	
	String Bookname;
	String Writername;
	int year;
	boolean available = true;
	@Override
	public String toString() {
	    return " Book Name  : "+Bookname+"\n"+ " Write Name  "+Writername+"\n"+ " YeaR  : "+year+"\n Availabality  "+available;
	}
	
	book(String name , String Wname , int year , boolean avail){
		
		this.Bookname = name;
		this.Writername=Wname;
		this.year = year;
		this.available=avail;
		
		
	}
	

}
