package util;

public class CurrencyConverter {
	
	public static double converter(double price, double amount) {
		
		double reais = (price*amount) + (price*amount)*0.06;
		return reais;
		
	}

}
