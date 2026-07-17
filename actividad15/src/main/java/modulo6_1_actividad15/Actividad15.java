package modulo6_1_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.println("Escribe 4 números para obtener el total");
    
    int suma = 0;
    
    for (int i = 1; i <= 4; i++) {	
    	int num = input.nextInt();
		suma += num; 
		  
	    }
   
    System.out.println("Total: " + suma);
  }
}
