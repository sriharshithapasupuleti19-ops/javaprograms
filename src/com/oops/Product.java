package com.oops;
 class Product {
	    private int productid;
	    private String productname;
	    private double price;
	    private int stockquantity;

	    // Constructor --> No return type
	    public Product(int productid, String productname, double price, int stockquantity) {
	        this.productid = productid;
	        this.productname = productname;
	        setprice(price);
	        setstockquantity(stockquantity);
	    }

	    // Getters
	    public int getproductid() {
	        return productid;
	    }

	    public String getproductname() {
	        return productname;
	    }

	    public double getprice() {
	        return price;
	    }

	    public int getstockquantity() {
	        return stockquantity;
	    }

	    // Setters
	    public void setproductid(int productid) {
	        this.productid = productid;
	    }

	    public void setproductname(String productname) {
	        this.productname = productname;
	    }

	    public void setprice(double price) {
	        if (price > 0) {
	            this.price = price;
	        } else {
	            System.out.println("Price must be greater than 0");
	        }
	    }

	    
	    public void setstockquantity(int stockquantity) {
	        if (stockquantity >= 0) {
	            this.stockquantity = stockquantity;
	        } else {
	            System.out.println("Stock cannot be negative!!");
	        }
	    }

	    public void updatestock(int quantity) {
	        if (quantity > 0) {
	            stockquantity += quantity;
	            System.out.println("Stock updated successfully.");
	        } else {
	            System.out.println("Quantity must be greater than 0.");
	        }
	    }

	    public void sellProduct(int quantity) {
	        if (quantity <= 0) {
	            System.out.println("Invalid quantity.");
	        } else if (quantity > stockquantity) {
	            System.out.println("Cannot sell more than available stock.");
	        } else {
	            stockquantity -= quantity;
	            System.out.println("Product sold successfully.");
	        }
	    }

	    public void getProductDetails() {
	        System.out.println("Product ID: " + productid);
	        System.out.println("Product Name: " + productname);
	        System.out.println("Price: " + price);
	        System.out.println("Stock Quantity: " + stockquantity);
	    }

	   
	    public static void main(String[] args) {

	        Product p1 = new Product(101, "Laptop", 55000, 10);

	        p1.getProductDetails();
	        System.out.println("-----------");

	        p1.updatestock(5);
	        p1.sellProduct(8);

	        System.out.println("-----------");
	        p1.getProductDetails();
	    }
	}