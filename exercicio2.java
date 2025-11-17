package listaDeExercicios;

import java.util.Scanner;

public class exercicio2 {
	
		public static void main(String[] args) {
			
			 Scanner ler = new Scanner(System.in);
			 
			 int[] a = new int[5];
			 		 
		        for (int i = 0; i < 5; i++) {
		        	System.out.println("Por favor, digite 5 números inteiros:");
		            System.out.println(" "+ (i+1) + ": ");
		            a[i] = ler.nextInt();
		}
		        		        
		        System.out.println("--- Tabuadas ---");
		        for (int elemento : a) {
		            System.out.println("Tabuada do " + elemento + ":");
		            for (int i = 1; i <= 10; i++) {
		                System.out.println(elemento + " x " + i + " = " + (elemento * i));
		            }		            		           
		        }       
		    }
		}		        