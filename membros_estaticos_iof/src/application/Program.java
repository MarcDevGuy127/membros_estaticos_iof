package application;

import java.util.Locale;
import java.util.Scanner;

import util.CurrencyConverter;

public class Program {

	public static void main(String[] args) {
		/* Faça um programa para ler a cotacao em dolar, e depois um valor em dolares
		 * a ser comprado por uma pessoa em reais. Informar quantos reais a pessoa vai
		 * pagar pelos dólares, considerando ainda que a pessoa tera que pagar 6% de IOF
		 * sobre o valor em dolar. 
		 */
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is the dollar price?");
		double price = sc.nextDouble();
		
		System.out.println("How many dollars will be bought?");
		double quantity = sc.nextDouble();
		
		CurrencyConverter.calcAmount(price, quantity);
				
		System.out.printf("Amount to be paid in reais = %.2f", CurrencyConverter.calcTotal(price, quantity));
		
		sc.close();
	}

}
