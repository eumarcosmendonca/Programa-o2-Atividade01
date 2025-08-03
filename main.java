package Program;

import java.util.Scanner;

import Entities.Product;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter product data:");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.println();
		System.out.println("Price: ");
		Double price = sc.nextDouble();
		System.out.println();
		System.out.print("Quantity in stock: ");
		Integer quantity = sc.nextInt();
		Product product = new Product(name, price, quantity);
		System.out.println(product);
		System.out.print("Enter the number of products to be added in stock: ");
		Integer addQuantity = sc.nextInt();
		product.Addproducts(addQuantity);
		System.out.println(product);
		System.out.print("Enter the number of products to be removed from stock: ");
		Integer removeQuantity = sc.nextInt();
		product.RemoveProducts(removeQuantity);
		System.out.println(product);
		
		sc.close();
		
	}
	
}