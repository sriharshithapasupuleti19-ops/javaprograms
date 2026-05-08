package com.constuctor;

 class Vehicle {
	String registationNumber;
	double price;
	
	Vehicle(String registationNumber,double price){
		this.registationNumber=registationNumber;
		this.price    = price;
		System.out.println("two arg constructer called");
	}
	Vehicle(Vehicle c){
		this.registationNumber= c.registationNumber;
		this.price  = c.price;
		
	}
 }
	class Car extends  Vehicle{
		String model;
		String ownerName;
		
		Car(String registationNumber,double price,String model,String ownerName){
			super(registationNumber,price);
			this.model=model;
			this.ownerName=ownerName;
			System.out.println("four arg constructer called");
		}
		Car(Car c){
			super(c);
			this.model = c.model;
			this.ownerName = c.ownerName;
			
		}
		void display() {
			System.out.println("Registation Number:"+registationNumber);
			System.out.println(" Car Price:"+price);
			System.out.println(" Car Model:"+model);
			System.out.println("Owner Name:"+ownerName);
			
		}
	public static void main(String[] args) {
		
		Car c = new Car("TN987654",19000000.00,"Maruthi","Sri");
		
		
		Car c2 = new Car(c);
		c.display();
			

	}

}


