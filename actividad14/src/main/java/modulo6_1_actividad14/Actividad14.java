package modulo6_1_actividad14;

public class Actividad14 {
  public static void main(String[] args) {
    // TODO: genera las potencias.
	  System.out.print("Genera: ");
	  for(int i = 1 ; i <= 6; i ++) {
		  double total = Math.pow(2, i);
		  System.out.print(+Math.round(total)+ " ");
	  }
	  
  }
}
