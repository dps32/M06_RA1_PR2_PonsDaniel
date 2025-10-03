package com.project;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import com.project.excepcions.IOFitxerExcepcio;
import com.project.objectes.PR121hashmap;

public class PR121mainLlegeix {
    private static String filePath = System.getProperty("user.dir") + "/data/PR121HashMapData.ser";

    public static void main(String[] args) {
        try {
            PR121hashmap hashMap = deserialitzarHashMap();
            hashMap.getPersones().forEach((nom, edat) -> System.out.println(nom + ": " + edat + " anys"));
        } catch (IOFitxerExcepcio e) {
            System.err.println("Error al llegir l'arxiu: " + e.getMessage());
        }
    }

    public static PR121hashmap deserialitzarHashMap() throws IOFitxerExcepcio {
        // *************** CODI PRÀCTICA **********************/
        FileInputStream is;
        try {
            is = new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(is);

            // deserialitzar el objecte
            PR121hashmap hashMap = (PR121hashmap) ois.readObject();
            ois.close();
            is.close();

            
            System.out.println("HashMap deserialitzat correctament de: " + filePath);
            return hashMap;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new IOFitxerExcepcio("Error en deserialitzar l'objecte HashMap. Classe no trobada.", e);
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOFitxerExcepcio("Error en deserialitzar l'objecte HashMap de: " + filePath + ". Assegura't que el fitxer existeix.", e);
        }
    }

    // Getter
    public static String getFilePath() {
        return filePath;
    }

    // Setter
    public static void setFilePath(String newFilePath) {
        filePath = newFilePath;
    }    
}