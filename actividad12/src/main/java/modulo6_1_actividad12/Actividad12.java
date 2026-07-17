package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: lee las notas y calcula la media.
    int Nnum = 5;
    double total = 0;
    for (int i = 0; i < Nnum; i++) {
    	double nota = input.nextDouble();
    	total += nota;
    }
    double media = total / Nnum;
    System.out.println("Media: " + media);
  }
}
