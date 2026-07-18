
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio5{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[] num = new int[12];
    for (int i = 0 ; i < num.length ; i++){
      System.out.println("Ingrese un numero entero (" + (i+1) + ") : ");
      num[i] = scanner.nextInt();1
      num[i] = num[i] + (i+1);
    }
    
    System.out.println("-Arreglo-");
    for (int i = 0; i < num.length; i++){
        System.out.println("Valores: " + num[i] + " / Posicion " + (i+1));
    }
  }
}