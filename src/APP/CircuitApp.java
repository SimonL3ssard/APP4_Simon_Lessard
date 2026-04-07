package APP;

import electrique.Composant;

import java.io.File;
import java.util.Scanner;


public class CircuitApp {
    private static final char fSep = File.separatorChar;
    private static final String pathIn1 = System.getProperty("user.dir") + fSep + "src" + fSep + "APP4donnees" + fSep + "fichiers_json" + fSep + "complexe_industriel_zone_nord.json";
    private static final String pathIn2 = System.getProperty("user.dir") + fSep + "src" + fSep + "APP4donnees" + fSep + "fichiers_json" + fSep + "eclairage_public_quartier.json";
    private static final String pathIn3 = System.getProperty("user.dir") + fSep + "src" + fSep + "APP4donnees" + fSep + "fichiers_json" + fSep + "reseau_secours_hopital.json";


    public CircuitApp() {
        DebuterEtFinDuPrograme();

    }


    private void ChoixDossierJson() {
        System.out.println("choisir un des circuit ");
        System.out.println("[1] complexe_industriel_zone_nord.json");
        System.out.println("[2] eclairage_public_quartier.json");
        System.out.println("[3] reseau_secours_hopital.json");

    }

    //choix du Circuit
    private void DebuterEtFinDuPrograme() {
        String name;
        boolean b;
        do {
            Scanner sc = new Scanner(System.in);
            ChoixDossierJson();
            name = sc.nextLine();
            b = SelectionnerLesChoixAttendue(name);


        } while (b);
        System.out.println("le programe est terminer");
    }

    private boolean SelectionnerLesChoixAttendue(String name) {
        int a = 0;

        try {
            a = Integer.parseInt(name);

        } catch (IllegalArgumentException e) {
            System.out.println("-"+ name + " n'est pas un choix valide un nombre");
            return true;
        }
        if (a <= 0 || a > 3) {
            System.out.println("Choisir parmis un des Circuits ");
            return true;

        } else {
            CircuitBuilder circuitBuilder = new CircuitBuilder();
//A optimiser
            if (a == 1) {
                Composant composant = circuitBuilder.construireCircuit(pathIn1);
                System.out.println("Résistance équivalente calculée : " + composant.calculerResistance() + " Ω");
            }
            if (a == 2) {
                Composant composant = circuitBuilder.construireCircuit(pathIn2);
                System.out.println("Résistance équivalente calculée : " + composant.calculerResistance() + " Ω");
            }
            if (a == 3) {
                Composant composant = circuitBuilder.construireCircuit(pathIn3);
                System.out.println("Résistance équivalente calculée : " + composant.calculerResistance() + " Ω");
            }
            String patate;
            do {
                System.out.println("Pour [R]éessayer fichier ou [Q]uitter le programe: •\t[R] Tester un autre fichier •\t[Q] Quitter :");
                Scanner sc = new Scanner(System.in);
                patate = sc.nextLine();
            } while (!(patate.equals("R") ||  patate.equals("Q")));
            if (patate.equals("Q")) {
                return false;
            }

            return true;
        }
    }

    static void main() {
        System.out.println("Démarage du programe \n");
        System.out.println("**************************");
        new CircuitApp();
    }
}
