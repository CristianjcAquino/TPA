package jrePotencia;

import java.util.Scanner;

public class programaPotencia {
public static void man(String[]args) {
Scanner ler=new Scanner(System.in);
int b,i,r;


  System.out.println("Insira a base");
  b=ler.nextInt();
  
  System.out.println("insira o expoente");
  i=ler.nextInt();
  
  r=b;
do {
 switch(i){
 case 1:
 break;
 case 0:
 r=1;
break;
default:
	r=r*b;
}
i--;
}while(i<1);
  System.out.println("potencia="+r);
  ler.close();	
}
}
