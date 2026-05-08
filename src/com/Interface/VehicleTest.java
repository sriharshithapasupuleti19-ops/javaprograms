package com.Interface;

public class VehicleTest {

	public static void main(String[] args) {
		  // Using Vehicle reference
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        
        // Calling methods
        v1.start();
        v2.start();

	}

}
