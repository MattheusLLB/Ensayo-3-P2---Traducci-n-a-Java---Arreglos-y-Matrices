
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio6{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[][] num = new int[3][4];
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j< num[i].length ; j++){
          System.out.println("Ingresar valor [" + (i+1) + "/" + (j+1) + "] :");
          num[i][j] = scanner.nextInt();
      }
    }
    System.out.println("");
    System.out.println("-Matriz 3x4-");
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j < num[i].length ; j++){
          System.out.print(num[i][j] + "   ");
      }
      System.out.println("");
    }
  }
}