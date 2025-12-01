package nascimento;

import java.util.Scanner;

public class idade {
	

	
	public static void main(String args[]) {
		
		Scanner ler = new Scanner(System.in);

		int at,nas,idade;

		System.out.println("digite data atual");
		at = ler.nextInt();
		
		System.out.println("digite data de nascimento");
		nas = ler.nextInt();
		
		idade = at - nas;
		
		System.out.println("idade: "+idade);
	

		if(idade < 18) { 
	System.out.println("menor de idade");
	
		}else {
	System.out.println("maior de idade");
	
	
	
	System.out.println("idade: "+idade);
		}
}
	}



