package primera_classe;

import java.util.Scanner;

public class exercici_01 {

    static void esPar(int numero) {
        if (numero % 2 != 0) {
            System.out.println("El número es impar");
        } else {
            System.out.println("El número es par");
        }
    }

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        int numero;

        System.out.println("Introdueix un número:");
        while (!lectura.hasNextInt()) {
            System.out.println("Has de posar un número enter");
            lectura.next();
        }
        numero = lectura.nextInt();

        esPar(numero);
    }
}