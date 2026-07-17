package modulo6_1_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: lee N valores y calcula la suma.
    
    int total = 0;
    
    
    for(int i = 0; i < 2; i++) {
    	 System.out.println("Ingresa un número: ");
    	int suma =  input.nextInt();
    	total += suma;    	
    }
    System.out.println("Suma: " + total);
  }
}
