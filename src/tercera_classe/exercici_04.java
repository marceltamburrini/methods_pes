package tercera_classe;

import java.util.Scanner;

public class exercici_04 {

    static double calculadora(double venta) {
        double resultat;

        if (venta < 20000) {
            resultat = 7000 + venta * 0.02;
        } else if (venta <= 50000) {
            resultat = 15000 + venta * 0.03;
        } else {
            resultat = 20000 + venta * 0.12;
        }
        return resultat;
    }

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        System.out.println("Introdueix el cost de la venta: ");
        double venta = lectura.nextDouble();

        double resultat = calculadora(venta);

        System.out.println("T'emportes " + resultat + " euros d'aquesta venta.");

    }
}