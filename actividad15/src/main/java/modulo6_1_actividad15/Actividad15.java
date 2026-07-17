package modulo6_1_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    int total = 0;
    for (int i = 0; i < 5; i++) {
    	int a = input.nextInt();
    	total += a;
    }
    System.out.println("Total: " + total);
  }
}
