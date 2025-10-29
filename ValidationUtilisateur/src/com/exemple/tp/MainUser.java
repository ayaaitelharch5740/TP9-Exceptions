package com.exemple.tp;

import java.io.FileWriter;
import java.io.IOException;


public class MainUser {
    public static void main(String[] args) {
        // Tableau de test avec différents cas
        User[] users = {
            new User("Alice", 30),   // valide
            new User("", 25),        // nom vide → invalide
            new User("Bob", 16)      // âge < 18 → invalide
        };

        // Parcourir chaque utilisateur et tenter la validation
        for (User u : users) {
            try {
                u.validate();  // peut lancer InvalidUserException
                System.out.println("Utilisateur validé : " + u);

            } catch (InvalidUserException e) {
                // Écriture dans le fichier error.log
                try (FileWriter fw = new FileWriter("error.log", true)) {
                    fw.write("Validation échouée : " + e.getMessage() + "\n");
                } catch (IOException io) {
                    // En cas d'erreur d'écriture du fichier log
                    System.err.println("Erreur lors de l'écriture du log : " + io.getMessage());
                }
            }
        }
    }
}
