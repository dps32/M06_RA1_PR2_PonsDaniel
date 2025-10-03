package com.project;

import com.project.excepcions.IOFitxerExcepcio;
import com.project.utilitats.UtilsCSV;

import java.util.List;
import java.util.Scanner;

public class PR123mainTreballadors {
    private String filePath = System.getProperty("user.dir") + "/data/PR123treballadors.csv";
    private Scanner scanner = new Scanner(System.in);

    // Getters i setters per a filePath
    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void iniciar() {
        boolean sortir = false;

        while (!sortir) {
            try {
                // Mostrar menú
                mostrarMenu();

                // Llegir opció de l'usuari
                int opcio = Integer.parseInt(scanner.nextLine());

                switch (opcio) {
                    case 1 -> mostrarTreballadors();
                    case 2 -> modificarTreballadorInteractiu();
                    case 3 -> {
                        System.out.println("Sortint...");
                        sortir = true;
                    }
                    default -> System.out.println("Opció no vàlida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Si us plau, introdueix un número vàlid.");
            } catch (IOFitxerExcepcio e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    // Mètode que mostra el menú
    private void mostrarMenu() {
        System.out.println("\nMenú de Gestió de Treballadors");
        System.out.println("1. Mostra tots els treballadors");
        System.out.println("2. Modificar dades d'un treballador");
        System.out.println("3. Sortir");
        System.out.print("Selecciona una opció: ");
    }

    // Mètode per mostrar els treballadors llegint el fitxer CSV
    public void mostrarTreballadors() throws IOFitxerExcepcio {
        // *************** CODI PRÀCTICA **********************/
        List<String> treballadorsCSV = llegirFitxerCSV();
        System.out.println("\n=== Llista de Treballadors ===");
        UtilsCSV.llistar(treballadorsCSV);
    }

    // Mètode per modificar un treballador (interactiu)
    public void modificarTreballadorInteractiu() throws IOFitxerExcepcio {
        List<String> treballadorsCSV = llegirFitxerCSV();
        
        // id del treballador
        System.out.print("\nIntrodueix l'ID del treballador que vols modificar: ");
        String id = scanner.nextLine();

        // quina dada es modificara
        System.out.print("Quina dada vols modificar (Nom, Cognom, Departament, Salari)? ");
        String columna = scanner.nextLine();

        // nou valor
        System.out.print("Introdueix el nou valor per a " + columna + ": ");
        String nouValor = scanner.nextLine();

        // obtindre el numero de línia del treballador amb el ID especificat
        int numLinia = UtilsCSV.obtenirNumLinia(treballadorsCSV, "Id", id);
        
        if (numLinia == -1) {
            throw new IOFitxerExcepcio("No s'ha trobat cap treballador amb l'ID: " + id);
        }
        
        UtilsCSV.actualitzarLinia(treballadorsCSV, numLinia, columna, nouValor);
        
        // Mostrem la taula amb les modificacions
        System.out.println("\n=== Treballadors amb modificacions ===");
        UtilsCSV.llistar(treballadorsCSV);
        
        // proposem guardar canvis
        System.out.print("\nVols guardar els canvis al fitxer? (s/n): ");
        String resposta = scanner.nextLine().trim().toLowerCase();
        
        if (resposta.equals("s") || resposta.equals("si") || resposta.equals("sí")) {
            escriureFitxerCSV(treballadorsCSV);
            System.out.println("Canvis guardats correctament.");
        } else {
            System.out.println("Canvis no guardats.");
        }
    }

    // Mètode que modifica treballador (per a tests i usuaris) llegint i escrivint sobre disc
    public void modificarTreballador(String id, String columna, String nouValor) throws IOFitxerExcepcio {
        // *************** CODI PRÀCTICA **********************/
        // llegir el csv
        List<String> treballadorsCSV = llegirFitxerCSV();
        
        int numLinia = UtilsCSV.obtenirNumLinia(treballadorsCSV, "Id", id);
        
        if (numLinia == -1) {
            throw new IOFitxerExcepcio("No s'ha trobat cap treballador amb l'ID: " + id);
        }
        
        // actualitzar la linia amb el nou valor
        UtilsCSV.actualitzarLinia(treballadorsCSV, numLinia, columna, nouValor);
        
        // Mostrar la taula amb les modificacions
        System.out.println("\n=== Treballadors amb modificacions ===");
        UtilsCSV.llistar(treballadorsCSV);
        
        escriureFitxerCSV(treballadorsCSV);
        System.out.println("Canvis guardats correctament.");
    }

    private List<String> llegirFitxerCSV() throws IOFitxerExcepcio {
        List<String> treballadorsCSV = UtilsCSV.llegir(filePath);
        if (treballadorsCSV == null) {
            throw new IOFitxerExcepcio("Error en llegir el fitxer.");
        }
        return treballadorsCSV;
    }

    // escriure el fitxer CSV
    private void escriureFitxerCSV(List<String> treballadorsCSV) throws IOFitxerExcepcio {
        try {
            UtilsCSV.escriure(filePath, treballadorsCSV);
        } catch (Exception e) {
            throw new IOFitxerExcepcio("Error en escriure el fitxer.", e);
        }
    }

    public static void main(String[] args) {
        PR123mainTreballadors programa = new PR123mainTreballadors();
        programa.iniciar();
    }    
}
