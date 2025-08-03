package Entities;

public class Product {
	
	private String name;
	private Double price;
	private Integer quantity;
	
	public Product(String name, Double price, Integer quantity) {
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public Double TotalValueInStock() {
		return this.price * this.quantity;
	}
	
	public void Addproducts(Integer quantity) {
		this.quantity = this.quantity + quantity;
	}
	
	public void RemoveProducts(Integer quantity) {
		this.quantity = this.quantity - quantity;
	}

	@Override
	public String toString() {
		return "Product data: " + this.name + " $ " + this.price + ", " + this.quantity + " units, Total: $ " + TotalValueInStock();
	}
	
}
