package util;

public class CurrencyConverter {
	
	public static final double TAX = 0.6;

	public static double calcAmount(double price, double quantity) {
		
		return price * quantity;
	}
	
	public static double calcTax(double price, double quantity) {
		
		return calcAmount(price, quantity) - price * quantity * TAX;
	}
	
	public static double calcTotal(double price, double quantity) {
		
		return calcAmount(price, quantity) - calcTax(price, quantity);
	}
}
