
package encontrarnumeromayorymenor;
import java.util.Scanner;

public class Encontrarnumeromayorymenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] numeros = new int[8];
        
        for (int i = 0; i < numeros.length; i++){
            System.out.print("Ingrese el numero" + (i + 1) + ":");
            numeros[i] = scanner.nextInt();
        }
        int mayor = numeros[0];
        int menor = numeros[0];
        
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor){
                mayor = numeros[i];
            }
            if(numeros[i] < menor){
                menor = numeros[i];
            }
        }
        System.out.println("\nLista de numeros Ingresados");
        for (int num : numeros){
            System.out.print(num + " ");
        }
        System.out.println("\nnumero mayor: " + mayor);
        System.out.println("numero menor: " + menor);
        
        scanner.close();
    }
    
}
