
import java.util.*;
import java.util.stream.*;

class Etudiant {
    private String nom;
    private double moyenne;
    
    public Etudiant(String nom, double moyenne) {
        this.nom = nom;
        this.moyenne = moyenne;
    }
    
    public String getNom() { return nom; }
    public double getMoyenne() { return moyenne; }
    
    public String getMention() {
        if (moyenne >= 16) return "Très Bien";
        else if (moyenne >= 14) return "Bien";
        else if (moyenne >= 12) return "Assez Bien";
        else if (moyenne >= 10) return "Passable";
        else return "Insuffisant";
    }
    
    @Override
    public String toString() {
        return String.format("%-10s : %.2f/20 (%s)", nom, moyenne, getMention());
    }
}

public class exercice3 {
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("        TP JAVA - EXERCICE 3");
        System.out.println("     API Stream - Collections");
        System.out.println("═══════════════════════════════════════\n");
        
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 15.5),
            new Etudiant("Bob", 8.0),
            new Etudiant("Charlie", 12.0),
            new Etudiant("David", 18.0),
            new Etudiant("Eve", 9.5),
            new Etudiant("Frank", 14.0),
            new Etudiant("Grace", 16.5),
            new Etudiant("Henry", 11.0),
            new Etudiant("Iris", 13.5),
            new Etudiant("Jack", 17.0)
        );
        
        System.out.println("📊 LISTE COMPLÈTE DES ÉTUDIANTS :");
        System.out.println("─────────────────────────────────────");
        etudiants.forEach(System.out::println);
        
        System.out.println("\n1️⃣  FILTRAGE : Moyenne > 10");
        System.out.println("─────────────────────────────────────");
        
        List<Etudiant> admis = etudiants.stream()
            .filter(e -> e.getMoyenne() > 10)
            .toList();
        
        System.out.println("Étudiants admis (> 10) : " + admis.size() + "/" + etudiants.size());
        admis.forEach(e -> System.out.println("  ✓ " + e.getNom() + " : " + e.getMoyenne()));
    
        System.out.println("\n2️⃣  TRI : Par moyenne décroissante");
        System.out.println("─────────────────────────────────────");
        
        List<Etudiant> tries = etudiants.stream()
            .sorted((e1, e2) -> Double.compare(e2.getMoyenne(), e1.getMoyenne()))
            .toList();
        
        System.out.println("Classement :");
        for (int i = 0; i < tries.size(); i++) {
            Etudiant e = tries.get(i);
            System.out.printf("  %2d. %-10s : %.2f/20\n", i+1, e.getNom(), e.getMoyenne());
        }
        
        System.out.println("\n3️⃣  TRANSFORMATION : Noms en majuscules");
        System.out.println("─────────────────────────────────────");
        
        List<String> nomsMajuscules = etudiants.stream()
            .map(Etudiant::getNom)
            .map(String::toUpperCase)
            .toList();
        
        System.out.println("Noms en MAJUSCULES :");
        nomsMajuscules.forEach(nom -> System.out.println("  • " + nom));
        
        System.out.println("\n4️⃣  CALCULS : Statistiques");
        System.out.println("─────────────────────────────────────");
      
        double moyenneGenerale = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .average()
            .orElse(0.0);
     
        double meilleureNote = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .max()
            .orElse(0.0);
        
        double pireNote = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .min()
            .orElse(0.0);
        
        double sommeNotes = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .sum();
        
        System.out.println(" STATISTIQUES :");
        System.out.printf("  • Moyenne générale : %.2f/20\n", moyenneGenerale);
        System.out.printf("  • Meilleure note   : %.2f/20\n", meilleureNote);
        System.out.printf("  • Pire note        : %.2f/20\n", pireNote);
        System.out.printf("  • Somme des notes  : %.2f\n", sommeNotes);
        System.out.println("  • Nombre d'étudiants : " + etudiants.size());
        
        System.out.println("\n5️  SYNTHÈSE FORMATÉE");
        System.out.println("─────────────────────────────────────");
        
        System.out.println("+-------------------+--------+-------------+");
        System.out.println("| Nom               | Note   | Mention     |");
        System.out.println("+-------------------+--------+-------------+");
        
        etudiants.stream()
            .sorted((e1, e2) -> Double.compare(e2.getMoyenne(), e1.getMoyenne()))
            .forEach(e -> {
                System.out.printf("| %-17s | %6.2f | %-11s |\n",
                    e.getNom(), e.getMoyenne(), e.getMention());
            });
        
        System.out.println("+-------------------+--------+-------------+");
        System.out.printf("| MOYENNE GÉNÉRALE  | %6.2f |             |\n", moyenneGenerale);
        System.out.println("+-------------------+--------+-------------+");
        
    }
}