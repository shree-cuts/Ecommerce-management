package com.ecommerce.main;
import java.util.Scanner;

import com.ecommerce.dao.productDAO;
import com.ecommerce.model.product;

public class Mainapp {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        productDAO dao = new productDAO();

	        while (true) {
	            System.out.println("\n1. Add Product");
	            System.out.println("2. View Products");
	            System.out.println("3. Delete Product");
	            System.out.println("4. Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.print("Name: ");
	                    String name = sc.next();

	                    System.out.print("Price: ");
	                    double price = sc.nextDouble();

	                    System.out.print("Quantity: ");
	                    int qty = sc.nextInt();

	                    dao.addProduct(new product(name, price, qty));
	                    break;

	                case 2:
	                    dao.viewProducts();
	                    break;

	                case 3:
	                    System.out.print("Enter ID: ");
	                    int id = sc.nextInt();
	                    dao.deleteProduct(id);
	                    break;

	                case 4:
	                    System.exit(0);
	            }
	        }

	}

}
