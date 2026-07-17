package modulo6_1_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
//    Scanner input = new Scanner(System.in);
    // TODO: lee las notas y calcula la media.
    Scanner sc = new Scanner(System.in);
    double nota = 0;
    double total=0;

    System.out.println("Cuantas notas tienes.");
    int numeroNotas= sc.nextInt();
    System.out.println("Escribe todas las notas(si tiene decimales tambien se incluyen.)");
    
    for(int i = 0; i < numeroNotas; i++ ) {
        nota = sc.nextDouble();
        total += nota;
    }
    
    System.out.println("Nota media: " + total / numeroNotas);

    
  }
}
