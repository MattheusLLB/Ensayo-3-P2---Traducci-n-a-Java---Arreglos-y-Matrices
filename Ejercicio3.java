
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio3{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int [] num = new int[15];
    System.out.println("Ingrese un numero (1) : ");
    num[0] = scanner.nextInt();
    int mayor = num[0];
    int menor = num[0];
    int posMayor = 0, posMenor = 0;
    for (int i = 1 ; i < num.length ; i++){
      System.out.println("Ingrese un numero (" + (i+1) + ") : ");
      num[i] = scanner.nextInt();
      if (num[i] > mayor){
          mayor = num[i];
          posMayor = i;
      }
      if (num[i] < menor){
          menor = num[i];
          posMenor = i;
      }
    }
    System.out.println("El numero mayor es " + mayor + " en la posicion " + (posMayor + 1) );
    System.out.println("El numero menor es " + menor + " en la posicion " + (posMenor + 1));
    
  }
}