import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer[] arreglo = new Integer[10];
        int numero = 0, posicion = 0;

        for(int i = 0; i < arreglo.length-2; i++) {
            System.out.print("Ingresa un valor (posicion " + i + "): ");
            arreglo[i] = sc.nextInt();
        }
        
        System.out.println("");

        System.out.print("Ingresa un numero: ");
        numero = sc.nextInt();
        System.out.print("Ingresa una posicion: ");
        posicion = sc.nextInt();

        if(arreglo[posicion] == null) {
            arreglo[posicion] = numero;
        }else{
            for(int i = arreglo.length-1; i > posicion; i--) {
                arreglo[i] = arreglo[i-1];
            }
            arreglo[posicion] = numero;
        }

        System.out.println("");

        for(int i = 0; i < arreglo.length; i++) {
            System.out.print("[" + arreglo[i] + "] ");
        }
        System.out.println("");
    }
}
