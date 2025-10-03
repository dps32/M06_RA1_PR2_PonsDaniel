package com.project;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

import com.project.excepcions.IOFitxerExcepcio;

public class PR120mainPersonesHashmap {
    private static String filePath = System.getProperty("user.dir") + "/data/PR120persones.dat";

    public static void main(String[] args) {
        HashMap<String, Integer> persones = new HashMap<>();
        persones.put("Anna", 25);
        persones.put("Bernat", 30);
        persones.put("Carla", 22);
        persones.put("David", 35);
        persones.put("Elena", 28);

        try {
            escriurePersones(persones);
            llegirPersones();
        } catch (IOFitxerExcepcio e) {
            System.err.println("Error en treballar amb el fitxer: " + e.getMessage());
        }
    }

    // Getter per a filePath
    public static String getFilePath() {
        return filePath;
    }

    // Setter per a filePath
    public static void setFilePath(String newFilePath) {
        filePath = newFilePath;
    }

    // Mètode per escriure les persones al fitxer
    public static void escriurePersones(HashMap<String, Integer> persones) throws IOFitxerExcepcio {
        File f = new File(filePath);
        f.getParentFile().mkdirs(); // asegurem que existeixi el directori

        FileOutputStream fos = null;
        DataOutputStream dos = null;
        try {
            fos = new FileOutputStream(f);
            dos = new DataOutputStream(fos);
            dos.writeInt(persones.size()); // la mida del map
            for (Map.Entry<String, Integer> entry : persones.entrySet()) {
                dos.writeUTF(entry.getKey());  // escriure nom
                dos.writeInt(entry.getValue()); // escriure edat
            }
            dos.flush();
            dos.close();
            fos.close();
        } catch (IOException e) {
            throw new IOFitxerExcepcio("Error en escriure les persones al fitxer", e);
        } finally {
            try {
                if (dos != null) { dos.close(); }
                if (fos != null) { fos.close(); }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Mètode per llegir les persones des del fitxer
    public static void llegirPersones() throws IOFitxerExcepcio {
        File f = new File(filePath);
        if (!f.exists()) {
            throw new IOFitxerExcepcio("Error en llegir les persones del fitxer", new FileNotFoundException(filePath));
        }
        
        FileInputStream fis = null;
        DataInputStream dis = null;
        try {
            fis = new FileInputStream(f);
            dis = new DataInputStream(fis);
            int size = dis.readInt(); // mida del map
            HashMap<String, Integer> persones = new HashMap<>();
            for (int i = 0; i < size; i++) {
                String nom = dis.readUTF();  // llegir nom
                int edat = dis.readInt();    // llegir edat
                persones.put(nom, edat);
            }

            // Mostrar contingut
            persones.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByKey()) // ordenar per nom
                    .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue() + " anys"));
            dis.close();
            fis.close();
        } catch (IOException e) {
            throw new IOFitxerExcepcio("Error llegint el fitxer: " + e.getMessage());
        } finally {
            try {
                if (dis != null) { dis.close(); }
                if (fis != null) { fis.close(); }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
