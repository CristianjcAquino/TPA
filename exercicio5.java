package listaDeExercicios;

import java.util.Scanner;

public class exercicio5 {
	
	public static void main(String[] args) { 
		
		Scanner ler = new Scanner(System.in);
        
        int[] A = new int[10];      
        int i;            
        int elemento;  
        int j;
              
     
        for (i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º numero inteiro: ");
            A[i] = ler.nextInt();
        }

        System.out.println("\n- Divisores de cada numero -");
        
     
        for (i = 0; i < 10; i++) {
            elemento = A[i];
            
            System.out.print("Elemento " + elemento + ": Divisores: ");
            
          
            if (elemento > 0) {
                j = 1;
                while (j <= elemento) {
                    if (elemento % j == 0) {
                        System.out.print(j);
                        
                     
                        if (j < elemento) { 
                            System.out.print(", ");
                        }
                    }
                    j = j + 1;
                }
            } else {
              
                System.out.print("Não possui divisores.");
            }
            
            System.out.println();
        }
        
    
	}
}