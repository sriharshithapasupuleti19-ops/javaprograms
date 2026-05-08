package com.constuctor;

public class Movie {
	String MovieName;
	String hero;
	String heroine;
	double budget;
	
	Movie(){
		this ("bahubali");
		System.out.println("no arg constructer called");
	}
	Movie(String MovieName){
		this(MovieName ," Prabhas");
		
			System.out.println("one arg constructer called");
	}
	Movie(String MovieName, String hero){
		this(MovieName,hero,"Anuska");
		System.out.println("two ar constructer called");
	}
	Movie(String MovieName, String hero,String heroine){
		this(MovieName,hero,heroine,10000000);
		System.out.println("three arg constructer called");
	}
	Movie(String MovieName, String hero,String heroine,double budget){
		
		this.MovieName = MovieName;
		this.hero = hero;
		this.heroine = heroine;
		this.budget = budget;
		System.out.println("four arg constructer called");
	}

	
	public static void main(String[] args) {
		System.out.println("main method started");
		Movie m1= new Movie();
		m1.display();

	}
	void display() {
		System.out.println("MovieName:"+MovieName);
		System.out.println("hero:"+hero);
		System.out.println("heroine:"+heroine);
		System.out.println("budget:"+budget);
		

	}
}
