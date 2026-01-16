 class Division {
    public double diviserInstance (double a, double b){
        if (b ==0){
        throw new ArithmeticException("Division par zero impossible");
    } 
        return a / b;
    }

public static double diviser (double a, double b) {
    if (b == 0) {
        throw new ArithmeticException("Division par zero impossible");
    }
    return a / b;
}
 }

public class TestDivision {
    public static void main(String[] args) {
        Division d = new Division();
        double resultat1 = d.diviserInstance(10, 2);
        System.out.println("Resultat methode d'instance: " + resultat1);

        double resultat2 = Division.diviser(10, 2);
        System.out.println("Resultat methode statique: " + resultat2);

    }
}