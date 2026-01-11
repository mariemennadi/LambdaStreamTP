// ============================================
// EXERCICE 2 : Utilisation des Interfaces Standards
// ============================================

import java.util.*;
import java.util.function.*;
import java.util.Comparator;

public class exercice2 {
    
    public static void main(String[] args) {
      
        
        List<Integer> nombres = Arrays.asList(5, 12, 8, 15, 3, 20, 7, 18, 25, 9, 14, 30);
        System.out.println("Liste originale : " + nombres);
        
        Predicate<Integer> estPair = n -> n % 2 == 0;
        Predicate<Integer> estSuperieurA10 = n -> n > 10;
     
        List<Integer> pairs = nombres.stream()
            .filter(estPair)
            .toList();
        
        List<Integer> grandsPairs = nombres.stream()
            .filter(n -> n % 2 == 0 && n > 10)  // Version simplifiée
            .toList();
        
        System.out.println("• Nombres pairs : " + pairs);
        System.out.println("• Pairs et > 10 : " + grandsPairs);
        
        System.out.println("\n2️⃣  FUNCTION : Transformation de données");
        System.out.println("─────────────────────────────────────");
        
        List<String> mots = Arrays.asList("java", "stream", "lambda", "interface", "fonctionnel");
        System.out.println("Mots originaux : " + mots);
        
        Function<String, String> enMajuscules = s -> s.toUpperCase();
        
        Function<String, Integer> longueur = s -> s.length();
        
        System.out.println("• En majuscules : " + 
            mots.stream().map(enMajuscules).toList());
        System.out.println("• Longueurs : " + 
            mots.stream().map(longueur).toList());
        
        System.out.println("\n3️⃣  COMPARATOR : Tri personnalisé");
        System.out.println("─────────────────────────────────────");
        
        List<String> villes = Arrays.asList("Paris", "Lyon", "Marseille", "Paris", "Lyon", "Toulouse");
        System.out.println("Villes non triées : " + villes);
        
        List<String> villesTriees = villes.stream()
            .sorted()
            .toList();
        System.out.println("Villes triées : " + villesTriees);
        
        Comparator<String> parLongueur = (s1, s2) -> Integer.compare(s1.length(), s2.length());
        List<String> parLongueurTrie = villes.stream()
            .sorted(parLongueur)
            .toList();
        System.out.println("Tri par longueur : " + parLongueurTrie);
        
        System.out.println("\n4️⃣  CONSUMER & SUPPLIER");
        System.out.println("─────────────────────────────────────");
        
        Consumer<String> afficheur = s -> System.out.println("  → " + s);
        System.out.println("Consumer (affichage de mots) :");
        mots.forEach(afficheur);
        
        Supplier<Double> generateur = () -> Math.random() * 100;
        System.out.println("\nSupplier (génération aléatoire) :");
        System.out.println("  • Valeur : " + String.format("%.2f", generateur.get()));
        
        System.out.println("\n5️⃣  BONUS : Comparator avec classe simple");
        System.out.println("─────────────────────────────────────");
        
        class Etudiant {
            String nom;
            int note;
            
            Etudiant(String nom, int note) {
                this.nom = nom;
                this.note = note;
            }
            
            String getNom() { return nom; }
            int getNote() { return note; }
            
            @Override
            public String toString() {
                return nom + " : " + note + "/20";
            }
        }
        
        List<Etudiant> etudiants = Arrays.asList(
            new Etudiant("Alice", 15),
            new Etudiant("Bob", 12),
            new Etudiant("Charlie", 18),
            new Etudiant("David", 10)
        );
        
        System.out.println("Étudiants non triés :");
        etudiants.forEach(e -> System.out.println("  • " + e));
        
        List<Etudiant> etudiantsTries = etudiants.stream()
            .sorted(Comparator.comparingInt(Etudiant::getNote).reversed())
            .toList();
        
        System.out.println("\nÉtudiants triés par note décroissante :");
        etudiantsTries.forEach(e -> System.out.println("  • " + e));
        
    }
}