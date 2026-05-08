package com.oops;
//Encapsulation
//name and age are private → cannot be accessed directly from outside the class.
class Person{
	  private String name;
	    private int age;
	    
//Getter and Setter
//Data is controlled and secure.
public  String getName () {
	return name;
}
public void setName(String name) {
    this.name = name;
}
public int getAge() {
	return age;
}
public void SetAge(int age) {
	this.age=age;
}
}


//Abstraction
//Abstraction means hiding implementation details and showing only essential features.
abstract class Vehicle{
	abstract void start();//abstract method
	void stop() {
		System.out.println("Vehicle stopped");
	}
}


//Interface
//Interface is used for full abstraction (only method declarations).
interface Fuel{
	void FuelType();
}

//Inheritance+method overriding
//Method overriding means child class provides its own implementation of a parent class method.
//Inheritance means one class (child) acquires properties and methods of another class (parent).
class Car extends Vehicle implements Fuel{
	
// Method overriding(Runtime Polymorphism)
//When a subclass provides its own implementation of a method.
	@Override
	void start() {
		System.out.println("Car starts with key");
			
	}
	public void FuelType() {
		System.out.println("Petrol");
	}
	
	//Method overloading(compile-time polymorphism)
	//Same method name with different parameters.
	void speed(int s) {
		System.out.println("Speed:"+s);
	}
	void speed(int s,String unit) {
		System.out.println("Speed:"+s+" "+unit);
	}
}


// Another child class
class Bike extends Vehicle{

	@Override
	void start() {
		System.out.println("Bike starts with kick");
	}
	
}

//Main class
public class All {

	public static void main(String[] args) {
	//Encapsulation
		Person p = new Person();
		 p.setName("John");
		p.SetAge(25);
		System.out.println("Name:"+p.getName());
		System.out.println("Name:"+p.getAge());
		
		
		//Abstraction + inheritance + polymorphism
		Vehicle v;
		v= new Car();
		v.start();//runtime Polymorphism
		v.stop();
		v=new Bike();
		v.start();
		
		//Interface
		Car c=new Car();
		c.FuelType();
		
		//method overloading
		c.speed(80);
		c.speed(100,"Km/h");
	}

}
