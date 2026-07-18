
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio9{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[][] num = new int[5][5];;
    int mayor = Integer.MIN_VALUE;
    int menor = Integer.MAX_VALUE;
    for (int i = 0; i < num.length ; i++){
      for (int j =0; j< num[i].length ; j++){
          System.out.println("Ingresar valor [" + (i+1) + "/" + (j+1) + "] :");
          num[i][j] = scanner.nextInt();
          if (num[i][j] > mayor){
              mayor = num[i][j];
          }
          if (num[i][j] < menor){
              menor = num[i][j];
          }
      }
    }
    System.out.println("");
    System.out.println("-Matriz 5x5-");
    for (int i = 0 ; i < num.length ; i++){
      for (int j = 0; j < num[i].length ; j++){
            System.out.print(num[i][j] + "   ");
      }
      System.out.println("");
    }
    System.out.println("Numero mayor: " + mayor);
    System.out.println("Numero menor: " + menor);
  }
}