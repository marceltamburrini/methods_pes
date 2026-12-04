package tercera_classe;

import java.util.Scanner;

public class exercici_a_ma {

    static double preuAmbDescompte(double preu, double descompte) {
        double calculDescompte = preu * descompte / 100;
        double resultat = preu - calculDescompte;
        return resultat;
    }

    static double preuAmbIVA(double preu, double IVA) {
        double calculIVA = preu * IVA / 100;
        double resultat = preu + calculIVA;
        return resultat;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Introdueix el preu: ");
        double preu = input.nextDouble();

        System.out.print("Introdueix el descompte (%): ");
        double descompte = input.nextDouble();

        double IVA = 21;

        double preuDescomptat = preuAmbDescompte(preu, descompte);
        double preuFinal = preuAmbIVA(preuDescomptat, IVA);

        System.out.println("Preu amb descompte: " + preuDescomptat);
        System.out.println("Preu amb IVA: " + preuFinal);
    }
}