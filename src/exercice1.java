
@FunctionalInterface
interface Operation {
    double calculer(double a, double b);
}

public class exercice1 {
    public static void main(String[] args) {
        
        Operation addition = (x, y) -> x + y;
        Operation soustraction = (x, y) -> x - y;
        Operation multiplication = (x, y) -> x * y;
        
        Operation division = (x, y) -> {
            if (Math.abs(y) < 0.000001) { 
                throw new ArithmeticException(" Division par zéro interdite !");
            }
            return x / y;
        };
        
        
        System.out.println("🔹 Addition        : 12.5 + 7.3 = " + addition.calculer(12.5, 7.3));
        System.out.println("🔹 Soustraction    : 20.0 - 8.5 = " + soustraction.calculer(20.0, 8.5));
        System.out.println("🔹 Multiplication  : 6.25 × 4.0 = " + multiplication.calculer(6.25, 4.0));
        
        System.out.println("🔹 Division        : 15.0 ÷ 3.0 = " + division.calculer(15.0, 3.0));
        
        System.out.print("🔹 Division par 0  : 10.0 ÷ 0.0 = ");
        try {
            double result = division.calculer(10.0, 0.0);
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println("\n📌 PARTIE 3 : Utilisation dans un tableau");

        
        Operation[] operations = {addition, soustraction, multiplication, division};
        String[] noms = {"Addition", "Soustraction", "Multiplication", "Division"};
        double[][] valeurs = {{5, 3}, {10, 4}, {6, 7}, {15, 3}};
        
        for (int i = 0; i < operations.length; i++) {
            try {
                double resultat = operations[i].calculer(valeurs[i][0], valeurs[i][1]);
                System.out.printf("➤ %-15s : %.1f %s %.1f = %.2f\n",
                    noms[i],
                    valeurs[i][0],
                    i == 0 ? "+" : i == 1 ? "-" : i == 2 ? "×" : "÷",
                    valeurs[i][1],
                    resultat);
            } catch (ArithmeticException e) {
                System.out.printf("➤ %-15s : ERREUR - %s\n", noms[i], e.getMessage());
            }
        }
        
    }
}