
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio4{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int [] num = new int[20];
    int pares = 0, impares = 0, sumPares = 0, sumImpares = 0;
    for (int i = 0 ; i < num.length ; i++){
      System.out.println("Ingrese valor (" + (i+1) + ") : ");
      num[i] = scanner.nextInt();
      if (num[i] % 2 == 0){
          pares = pares + 1;
          sumPares = sumPares + num[i];
      }
      if (num[i] % 2 == 1){
          impares = impares + 1;
          sumImpares = sumImpares + num[i];
      }
    }
    System.out.println("Cantidad de numeros pares: " + pares + " / Suma de pares: " + sumPares );
    System.out.println("Cantidad de numeros impares: " + impares + " / Suma de impares: " + sumImpares );
    
  }
}