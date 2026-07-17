package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: lee las notas y calcula la media.
    
 int total = 0;
 int n = 3;
 
    
    
    for(int i = 0; i < n; i++) {
    	 System.out.println("Ingresa un número: ");
    	int suma =  input.nextInt();
    	total += suma; 
    	
    }
    double media = total/n;
    System.out.println("Media: " + media);
  }
}
