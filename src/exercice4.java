

import java.util.*;
import java.util.stream.*;
import java.util.DoubleSummaryStatistics;

public class exercice4 {
	
    static class Etudiant {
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
            return nom + ":" + String.format("%.1f", moyenne);
        }
    }
    
    public static void main(String[] args) {
  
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
            new Etudiant("Jack", 17.0),
            new Etudiant("Kevin", 14.5),
            new Etudiant("Lisa", 19.0),
            new Etudiant("Marie", 10.5),
            new Etudiant("Nicolas", 7.5),
            new Etudiant("Olivier", 16.0)
        );
        
        System.out.println("🎓 NOMBRE D'ÉTUDIANTS : " + etudiants.size());
     
        System.out.println("\n1️⃣  GROUPEMENT : Par mention");
        System.out.println("─────────────────────────────────────");
        
        Map<String, List<Etudiant>> parMention = etudiants.stream()
            .collect(Collectors.groupingBy(Etudiant::getMention));
     
        parMention.forEach((mention, liste) -> {
            System.out.println("\n" + mention.toUpperCase() + " (" + liste.size() + " étudiant(s)) :");
            liste.forEach(e -> System.out.printf("    • %-10s : %.2f/20\n", e.getNom(), e.getMoyenne()));
        });
        
        System.out.println("\n📊 RÉPARTITION PAR MENTION :");
        parMention.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                String mention = entry.getKey();
                int count = entry.getValue().size();
                double pourcentage = (count * 100.0) / etudiants.size();
                System.out.printf("  %-12s : %2d étudiant(s) (%.1f%%)\n", 
                    mention, count, pourcentage);
            });
        
        System.out.println("\n2️⃣  STATISTIQUES : Détail avec summaryStatistics");
        System.out.println("─────────────────────────────────────");
        
        DoubleSummaryStatistics stats = etudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .summaryStatistics();
        
        System.out.println(" STATISTIQUES COMPLÈTES :");
        System.out.println("  • Nombre     : " + stats.getCount());
        System.out.printf("  • Moyenne    : %.2f/20\n", stats.getAverage());
        System.out.printf("  • Minimum    : %.2f/20\n", stats.getMin());
        System.out.printf("  • Maximum    : %.2f/20\n", stats.getMax());
        System.out.printf("  • Somme      : %.2f\n", stats.getSum());
        
        System.out.println("\n3️⃣  FLATMAP : Collections imbriquées");
        System.out.println("─────────────────────────────────────");
   
        class Promotion {
            String nom;
            List<Etudiant> etudiants;
            
            Promotion(String nom, List<Etudiant> etudiants) {
                this.nom = nom;
                this.etudiants = etudiants;
            }
            
            List<Etudiant> getEtudiants() { return etudiants; }
        }
        
        List<Promotion> promotions = Arrays.asList(
            new Promotion("Promo 2023", Arrays.asList(
                new Etudiant("Alice", 15.5),
                new Etudiant("Bob", 8.0),
                new Etudiant("Charlie", 12.0)
            )),
            new Promotion("Promo 2024", Arrays.asList(
                new Etudiant("David", 18.0),
                new Etudiant("Eve", 9.5),
                new Etudiant("Frank", 14.0)
            ))
        );
        
        System.out.println(" PROMOTIONS :");
        promotions.forEach(p -> {
            System.out.println("  " + p.nom + " : " + 
                p.getEtudiants().size() + " étudiant(s)");
        });
        
        System.out.println("\n TOUS LES ÉTUDIANTS (flatMap) :");
        List<Etudiant> tousEtudiants = promotions.stream()
            .flatMap(p -> p.getEtudiants().stream())
            .toList();
        
        tousEtudiants.forEach(e -> 
            System.out.println("  • " + e.getNom() + " : " + e.getMoyenne() + "/20"));

        double moyenneTous = tousEtudiants.stream()
            .mapToDouble(Etudiant::getMoyenne)
            .average()
            .orElse(0);
        
        System.out.printf("\n📊 Moyenne toutes promotions : %.2f/20\n", moyenneTous);
        
       
        System.out.println("\n4️⃣  OPÉRATIONS SUPPLÉMENTAIRES");
        System.out.println("─────────────────────────────────────");
        
        System.out.println("Mentions distinctes :");
        etudiants.stream()
            .map(Etudiant::getMention)
            .distinct()
            .sorted()
            .forEach(m -> System.out.println("  • " + m));
        
        System.out.println("\nTop 3 des étudiants :");
        etudiants.stream()
            .sorted((e1, e2) -> Double.compare(e2.getMoyenne(), e1.getMoyenne()))
            .limit(3)
            .forEach(e -> System.out.printf("  🏆 %-10s : %.2f/20\n", e.getNom(), e.getMoyenne()));
        
        Map<Boolean, List<Etudiant>> partition = etudiants.stream()
            .collect(Collectors.partitioningBy(e -> e.getMoyenne() >= 10));
        
        System.out.println("\n📋 PARTITIONNEMENT (admis/ajournés) :");
        System.out.println("  • Admis (≥10)   : " + partition.get(true).size() + " étudiant(s)");
        System.out.println("  • Ajournés (<10): " + partition.get(false).size() + " étudiant(s)");
        
       
    }
}