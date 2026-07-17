package modulo6_1_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Escribe un numero que quieres que se sume");
    double numero = input.nextDouble();
    double total = 0;
    for(int i = 0; i <= 4; i++) {
    	total += numero;
    }
    System.out.println("Total: " + Math.round(total));

  }
}
