
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio1{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[] num = new int[10];
    for (int i = 0 ; i < num.length ; i++){
      System.out.println("Ingrese un numero entero:");
      num[i] = scanner.nextInt();
    }

    for (int i = 0 ; i < num.length ; i++){
      System.out.println("Posicion " + (i+1) + ": " + num[i]);
    }
  }
}