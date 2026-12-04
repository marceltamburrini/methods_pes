package segona_classe;

import java.util.Random;
import java.util.Scanner;

public class exercici_return_02 {

    static int contarEncerts(int[] aposta, int[] sorteig) {
        int encerts = 0;
        for (int i = 0; i < aposta.length; i++) {
            for (int j = 0; j < sorteig.length; j++) {
                if (aposta[i] == sorteig[j]) {
                    encerts++;
                }
            }
        }
        return encerts;
    }

    static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        Random random = new Random();

        int[] aposta = new int[6];
        int[] sorteig = new int[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Introdueix el número " + (i + 1) + " (0-49): ");
            aposta[i] = lectura.nextInt();
        }

        for (int i = 0; i < 6; i++) {
            sorteig[i] = random.nextInt(50);
        }

        int encerts = contarEncerts(aposta, sorteig);

        System.out.print("Números del sorteig: ");
        for (int i = 0; i < 6; i++) {
            System.out.print(sorteig[i] + " ");
        }
        System.out.println();
        System.out.println("Has encertat " + encerts + " números.");
    }
}