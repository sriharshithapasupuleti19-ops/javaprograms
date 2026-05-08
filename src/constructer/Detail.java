package constructer;

 class Book {
	String bookname;
	double price;
	
	Book(String bookname,double price){
		
		this.bookname=bookname;
		this.price=price;
		
		System.out.println("Two arg constructer called");
	}
	}
	 class Author extends Book{
		 String authorname;
			String authorplace;
		
			Author(String authorname,String authorplace,String bookname,double price){
		super(bookname,price);
			
			this.authorname=authorname;
			this.authorplace=authorplace;
			System.out.println("four arg constructer called");
	 }		 	
		void display() {
			System.out.println("bookname:"+bookname);
			System.out.println("bookprice:"+price);
			System.out.println("authorname:"+authorname);
			System.out.println("authorplace:"+authorplace);	
		}
	 }
	public class Detail{
		
	public static void main(String[] args) {
		
	Author b1 = new Author ("R.K.Narayana", "Tamil Nadu","Malgudi Days",450);
	
		b1.display();
	
		
		

	}

}
