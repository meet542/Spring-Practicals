package com.rays.autowiring.byName;

public class Order {

	private Payment payment;
	private Inventory inventory;

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}
	
	public void order(int items) {
		
		double perBook = 1000.0;
		
		double payAmount = perBook * items;
		
		int remainingBookStock = inventory.sold(items);
		double remainingBalance = payment.pay(payAmount);
		
		System.out.println("Order confirmed!!");
		System.out.println("Cost per Book: " + perBook);
		System.out.println("Total item to be order: " + items);
		System.out.println("Total Amount to be payed: " + payAmount);
		System.out.println("Remaining Balance: " + remainingBalance);
		System.out.println("Remaining Book Stock: " + remainingBookStock);
		
	}

}
