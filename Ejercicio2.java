
/**
 *
 * @author Matheus Leyner Lomas Barzallo
 */
import java.util.Scanner;
public class Ejercicio2{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    double[] num = new double[10];
    double suma = 0;
    double prom;
    for (int i = 0 ; i < num.length ; i++){
      System.out.println("Ingrese un numero real:");
      num[i] = scanner.nextDouble();
      suma = suma + num[i];
    }
    prom = suma / num.length;
    
    System.out.println("La suma total es : " + suma);
    System.out.println("El promedio de la suma es : " + prom);
  }
}