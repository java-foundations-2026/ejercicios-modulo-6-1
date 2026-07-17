package modulo6_1_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: lee N valores y calcula la suma.
    Scanner sc = new Scanner(System.in);
    System.out.println("Escribe el numero que quieres que se sumen");
    int n = sc.nextInt();
    int total = 0;
    for (int i = 0; i < n; i++) {
    	int usuarioNum = sc.nextInt();
    	total += usuarioNum;
    }
	System.out.println("Suma: "+total);

   
  }
}
