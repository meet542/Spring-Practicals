package com.rays.autowiring.byName;

public class Payment {

	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double pay(double amount) {

		if (amount > balance) {

			System.out.println("Available Balance : " + balance);
			throw new RuntimeException("Insufficient Balance");

		}

		balance = balance - amount;

		return balance;

	}

}
