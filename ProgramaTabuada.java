package jrelaco;
import java.util.*;
public class ProgramaTabuada {

	public static void Main(String[] args) {
	Scanner in=new Scanner(System.in);
    int i=1;
   int n,r;
    while(i<=10) {
    	System.out.println("digite seu numero da tabuada");
    	n= in.nextInt();
    	r=n*i;
    	System.out.println("seu reultado é:");
    	
    	i++;
    }
    
	}

}
