package com.javapocs.bookmyshowpoc;

class BookMyShow {

	int total_tickets = 30;
	
	synchronized void bookingTickets(int tickets, String name) {
		
		if (tickets <= total_tickets) {
			
			System.out.println(name+ ",\n 		"+ tickets + "Tickets have been booked Successfully!!");
			total_tickets -= tickets;
			System.out.println("		Available Tickets : "+total_tickets);
			
		}else {
			
			System.err.println("	SOLD OUT !!");
			System.err.println("	Available Tickets : " + total_tickets);
			
		}
		
	}
	
}
class Customer extends Thread{
	
	String customerName;
	int tickets;
	BookMyShow bms;
	
	public Customer(String customerName, int tickets, BookMyShow bms) {
		
		this.customerName = customerName;
		this.tickets = tickets;
		this.bms = bms;
		
	}	
	
		@Override
		public void run() {
			bms.bookingTickets(tickets,customerName);
		}
	
}
public class TestBookMyShow{
	
	static BookMyShow bms = new BookMyShow();
	
	public static void main(String[] args) {
		
		Customer c1 = new Customer("Pranvi",12,bms);
		c1.start();
		
		Customer c3 = new Customer("Priya",9,bms);
		c3.start();
		
		Customer c4 = new Customer("Shrishti",9,bms);
		c4.start();
		
		Customer c2 = new Customer("Aradhya",6,bms);
		c2.start();

	}
	
}
