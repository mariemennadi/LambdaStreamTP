

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class exercice5 {
    
    private static void creerFichierExemple(String chemin) {
        try {
            String contenu = """
                Les streams en Java permettent un traitement fonctionnel des collections.
                L'API Stream offre des opérations intermédiaires et terminales.
                Les expressions lambda simplifient l'écriture du code.
                Les interfaces fonctionnelles comme Predicate et Function sont très utiles.
                Le traitement parallèle est possible avec parallelStream.
                Java 8 a introduit ces fonctionnalités pour une programmation plus moderne.
                Les méthodes de référence (::) permettent encore plus de concision.
                L'approche fonctionnelle rend le code plus lisible et maintenable.
                Les streams peuvent traiter de grandes quantités de données efficacement.
                L'utilisation de Files.lines() est optimale pour les gros fichiers.
                """;
            
            Files.writeString(Paths.get(chemin), contenu);
            System.out.println("📄 Fichier créé : " + chemin);
        } catch (IOException e) {
            System.err.println("❌ Erreur création fichier : " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        
        String nomFichier = "texte_exemple.txt";
        
       
        
        if (!Files.exists(Paths.get(nomFichier))) {
            creerFichierExemple(nomFichier);
        } else {
            System.out.println(" Fichier existant : " + nomFichier);
        }
        
        try {
            
            long nombreLignes = Files.lines(Paths.get(nomFichier)).count();
            System.out.println(" Nombre de lignes : " + nombreLignes);
            
            System.out.println("\n Extrait (3 premières lignes) :");
            Files.lines(Paths.get(nomFichier))
                .limit(3)
                .forEach(ligne -> System.out.println("  • " + ligne));
            
            String contenu = Files.readString(Paths.get(nomFichier));
            
            List<String> mots = Arrays.stream(contenu.split("\\s+"))
                .map(mot -> mot.replaceAll("[^a-zA-ZÀ-ÿ-]", "").toLowerCase())
                .filter(mot -> !mot.isEmpty() && mot.length() > 1)
                .toList();
            
            System.out.println(" Nombre total de mots : " + mots.size());
            
            
            
            Optional<String> motLePlusLong = mots.stream()
                .max(Comparator.comparingInt(String::length));
            
            motLePlusLong.ifPresent(mot -> 
                System.out.println("🔍 Mot le plus long : \"" + mot + 
                    "\" (" + mot.length() + " lettres)"));
            
            List<Character> voyelles = Arrays.asList('a', 'e', 'i', 'o', 'u', 'y', 'à', 'é', 'è', 'ê');
            
            List<String> motsVoyelle = mots.stream()
                .filter(mot -> !mot.isEmpty() && voyelles.contains(mot.charAt(0)))
                .distinct()
                .sorted()
                .toList();
            
            System.out.println("\n Mots commençant par une voyelle :");
            System.out.println("   " + motsVoyelle.size() + " mots distincts");
            if (!motsVoyelle.isEmpty()) {
                System.out.print("   Exemples : ");
                motsVoyelle.stream()
                    .limit(10)
                    .forEach(m -> System.out.print(m + " "));
                if (motsVoyelle.size() > 10) {
                    System.out.print("...");
                }
                System.out.println();
            }
            
            
            double longueurMoyenne = mots.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0);
            System.out.printf(" Longueur moyenne des mots : %.2f lettres\n", longueurMoyenne);
            
            long motsUniques = mots.stream()
                .distinct()
                .count();
            System.out.println(" Nombre de mots uniques : " + motsUniques);
            
            System.out.println("\n Top 10 des mots les plus fréquents :");
            Map<String, Long> frequence = mots.stream()
                .collect(Collectors.groupingBy(
                    mot -> mot,
                    Collectors.counting()
                ));
            
            frequence.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(10)
                .forEach(entry -> 
                    System.out.printf("   %-15s : %3d occurrence(s)\n", 
                        entry.getKey(), entry.getValue()));
          
            System.out.println("\n6️⃣  TRAITEMENT LIGNE PAR LIGNE");
            System.out.println("─────────────────────────────────────");
            
            System.out.println("📋 Détail par ligne (avec numérotation) :");
            List<String> lignes = Files.readAllLines(Paths.get(nomFichier));
            
            for (int i = 0; i < lignes.size(); i++) {
                String ligne = lignes.get(i).trim();
                if (!ligne.isEmpty()) {
                    long motsDansLigne = Arrays.stream(ligne.split("\\s+"))
                        .filter(mot -> !mot.isEmpty())
                        .count();
                    System.out.printf("   Ligne %2d : %3d mots | %s\n", 
                        i+1, motsDansLigne, 
                        ligne.substring(0, Math.min(50, ligne.length())) + 
                        (ligne.length() > 50 ? "..." : ""));
                }
            }
            
            System.out.println("\n7️⃣  POUR LES GROS FICHIERS");
            System.out.println("─────────────────────────────────────");
            
            System.out.println("💡 Méthode optimisée avec Files.lines() :");
            System.out.println("""
               try (Stream<String> stream = Files.lines(Paths.get("gros_fichier.txt"))) {
                   stream.filter(ligne -> ligne.contains("Java"))
                         .map(String::toUpperCase)
                         .forEach(System.out::println);
               } catch (IOException e) {
                   e.printStackTrace();
               }
               """);
            
            
        } catch (IOException e) {
            System.err.println("❌ Erreur de lecture : " + e.getMessage());
        }
    }
}