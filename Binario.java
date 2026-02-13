package algoritmo;
import java.util.*;
public class Binario {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

       
        int[] numeros = {3, 7, 12, 18, 25, 31, 40, 46, 52, 60, 73};

        System.out.print("Introduce el número que quieres buscar: ");
        int buscado = sc.nextInt();

        int inicio = 0;
        int fin = numeros.length - 1;
        boolean encontrado = false;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (numeros[medio] == buscado) {
                System.out.println("El número " + buscado + " está en el índice " + medio);
                encontrado = true;
                break;
            } else if (buscado > numeros[medio]) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("El número " + buscado + " no está en el array.");
        }

        sc.close();
    }

	}

