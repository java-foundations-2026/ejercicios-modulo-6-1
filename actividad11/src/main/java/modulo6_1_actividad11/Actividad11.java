package modulo6_1_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.println("Cuántos números vas a sumar");
    int cantidad = input.nextInt();
    
    int suma = 0;
    
    // TODO: lee N valores y calcula la suma.
  
	  for (int i = 1; i <= cantidad; i++) {	
		  System.out.println("Escribe un número");
		  int num = input.nextInt();
	      suma += num; 
	    }
	  System.out.println("Suma: " + suma);
	  
  }
}
