package modulo6_1_actividad10;

public class Actividad10 {
  public static void main(String[] args) {
    // TODO: suma del 1 al 10.
	  int total = 0;  //inicializa una variable total

	  for(int i = 1; i <= 10; i++) {  // con el bucle for creo un contador del 1 al 10
		  total += i;				// en esta linea lo que se hace que el resultado de total es igual a total+i
		  System.out.println(total); // se imprime el resultado
	  }
  }
}
