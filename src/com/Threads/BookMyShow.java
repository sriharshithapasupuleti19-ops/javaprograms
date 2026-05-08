package com.Threads;

class TicketBooking{
	int TotalTickets=10;

public synchronized void bookMyTickets(int requestedTickets) {
	if(requestedTickets<= TotalTickets) {
		System.out.println("your tickets booked succesfully");
		System.out.println("total no.of tickets booked for you is:"+requestedTickets);
		
		TotalTickets=TotalTickets-requestedTickets;
		System.out.println("The reamaing tickets are:"+TotalTickets);	
	}else {
		System.err.println("Sorry Tickets have sold out:");
		System.err.println("The only avaliable Tickets are:"+ TotalTickets);
	}
}	
}
class UserThread extends Thread{
	TicketBooking booking;
	String userName;
	int requestedTickets;
	
	public UserThread(TicketBooking booking,String userName,int requestedTickets) {
		super();
		this.booking=booking;
		this.userName=userName;
		this. requestedTickets= requestedTickets;
		
	}
	public void run() {
		booking.bookMyTickets(requestedTickets);
	}
}
public class BookMyShow {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		TicketBooking booking= new TicketBooking();
		 UserThread user1=new  UserThread(booking,"Harshi",5);
		 user1.start();
		 UserThread user2=new  UserThread(booking,"sri",6);
		 user2.start();
		
		System.out.println("Main method ended");
		
	}

}
