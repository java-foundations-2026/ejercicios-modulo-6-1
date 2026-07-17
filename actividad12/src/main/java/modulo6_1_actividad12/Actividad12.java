package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    // TODO: lee las notas y calcula la media.
    int cantidad = input.nextInt();
    double suma = 0;

    for (int i = 1; i <= cantidad; i++) {
        suma += input.nextDouble();
    }

    double media = suma / cantidad;

    System.out.println("Media: " + media);

  }
}
