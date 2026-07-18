
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio10{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[][] num = new int[3][5];
    for (int i = 0; i < num.length ; i++){
      for (int j =0; j< num[i].length ; j++){
          System.out.println("Ingresar valor [" + (i+1) + "/" + (j+1) + "] :");
          num[i][j] = scanner.nextInt();
          num[i][j] = (num[i][j] + (i+1)) * (j+1);
      }
    }
    System.out.println("");
    System.out.println("-Matriz 3x5-");
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j < num[i].length ; j++){
            System.out.print(num[i][j] + "   ");
      }
      System.out.println("");
    }
  }
}