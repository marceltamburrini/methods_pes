package segona_classe;

import java.util.Scanner;

public class exercici_return_03 {

    static double suma(double num1, double num2) {
        return num1 + num2;
    }

    static double resta(double num1, double num2) {
        return num1 - num2;
    }

    static double producte(double num1, double num2) {
        return num1 * num2;
    }

    static double divisio(double num1, double num2) {
        return num1 / num2;
    }

    static double exponencial(double num1, double num2) {
        return (double) Math.pow(num1, num2);
    }

    static void menu() {
        System.out.println("-------MENÚ-------");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Producte");
        System.out.println("4. Divisió");
        System.out.println("5. Exponencial");
        System.out.println("------------------");
    }

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        System.out.print("Introdueix el primer número: ");
        double num1 = lectura.nextDouble();
        System.out.print("Introdueix el segon número: ");
        double num2 = lectura.nextDouble();

        boolean divisible = true;

        menu();
        System.out.print("Tria una opció: ");
        int opcio = lectura.nextInt();

        double resultat = 0;

        if (opcio == 1) {
            resultat = suma(num1, num2);
        } else if (opcio == 2) {
            resultat = resta(num1, num2);
        } else if (opcio == 3) {
            resultat = producte(num1, num2);
        } else if (opcio == 4) {
            if (num2 == 0) {
                System.out.println("No es pot dividir entre 0");
                divisible = false;
            } else {
                resultat = divisio(num1, num2);
            }
        } else if (opcio == 5) {
            resultat = exponencial(num1, num2);
        } else {
            System.out.println("Opció no vàlida");
        }

        if (divisible) {
            System.out.println("El resultat és: " + resultat);
        }
    }
}