package primera_classe;

import java.util.Scanner;

public class exemple_classe_01 {

    static void altaUsuari(){
        System.out.println("Acabas de donar-te d'altaUsuari a VivaGym");
    }

    static void baixaUsuari(){
        System.out.println("Acabas de donar-te de baixaUsuari a VivaGym");
    }

    static void main() {

        Scanner lectura = new Scanner(System.in);
        int opcio = 0;

        System.out.println("Tria una opció (1-2) per donar-te d'altaUsuari o de baixaUsuari a VivaGym");
        System.out.println("1 = altaUsuari");
        System.out.println("2 = baixaUsuari");

        if (lectura.hasNextInt()) {
            opcio = lectura.nextInt();
        } else {
            lectura.next();
        }

        while (opcio < 1 || opcio > 2) {
            System.out.println("Has d'escriure un enter del 1-2");
            if (lectura.hasNextInt()) {
                opcio = lectura.nextInt();
            } else {
                lectura.next();
            }
        }

        switch (opcio) {
            case 1 -> altaUsuari();
            case 2 -> baixaUsuari();
        }
    }
}