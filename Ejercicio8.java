
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio8{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[][] num = new int[4][4];
    int suma = 0;
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j< num[i].length ; j++){
          System.out.println("Ingresar valor [" + (i+1) + "/" + (j+1) + "] :");
          num[i][j] = scanner.nextInt();
      }
    }
    System.out.println("");
    System.out.println("-Matriz 4x4-");
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j < num[i].length ; j++){
            if (i == j){
                System.out.print(num[i][j]);
                suma = suma + num[i][j];
            }     
      }
      System.out.println("");
    }
    System.out.println("Suma de la diagonal principal: " + suma);
  }
}