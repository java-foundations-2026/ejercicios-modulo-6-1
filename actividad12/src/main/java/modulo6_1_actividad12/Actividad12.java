package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    // TODO: lee las notas y calcula la media.
    
    System.out.println("Cuántos notas son: ");
    int cantidad = input.nextInt();
    
    double suma = 0;
    
    // TODO: lee N valores y calcula la suma.
  
	  for (int i = 1; i <= cantidad; i++) {	
		  System.out.println("Escribe la nota: ");
		  double num = input.nextDouble();
	      suma += num/cantidad; 
	    }
	  System.out.println("Media: " + suma);
  }
}
