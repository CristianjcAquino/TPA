package sinal;

import java.util.Scanner;

public class sinais {

		
			public static void main(String args[]) {
				
		Scanner ler = new Scanner(System.in);
		
		int valor;
		
		System.out.println("digite o seu valor");
		valor = ler.nextInt();
		
	    if(valor < 0) { 
	    	System.out.println("negativo");
			
	    }else if (valor == 0) {
	    	System.out.println("neutro");

		}else {
			System.out.println("positivo");
		}
			}
}
		
		
