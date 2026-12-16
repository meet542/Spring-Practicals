package com.rays.autowiring.byName;

public class Inventory {

	private int bookStock;

	public int getBookStock() {
		return bookStock;
	}

	public void setBookStock(int bookStock) {
		this.bookStock = bookStock;
	}

	public int sold(int items) {
		
		if (bookStock < items) {
			
			System.out.println("Available inventory : " + bookStock);
			throw new RuntimeException("Inventory out of Stock");
			
		}

		bookStock = bookStock - items;
		return bookStock;
	}

}
