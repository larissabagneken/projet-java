import java.util.Scanner;
public class Moyenne
{
    public static void main(String[] args) {
        int i, nbEl,nbElsupMoy;
        double somme;
        double moyenne;

        Scanner sc = new Scanner(System.in);
        System.out.print("Combien d'elevess");
        nbEl = sc.nextInt();

        double[] notes = new double[nbEl];
        for (i=0; i<nbEl;i++) {
            System.out.print("Entrez la note numero " + (i+1) + " : ");
            notes[i] = sc.nextDouble();
        }
        for (i=0,somme=0;i<nbEl;i++) {
            somme = somme + notes[i];
        }
        moyenne = somme/nbEl;
        System.out.println("La moyenne de la classe est de : " + moyenne);
        for (i=0,nbElsupMoy=0;i<nbEl;i++) {
            if (notes[i]>moyenne) {
                nbElsupMoy++;
            }
        }
        System.out.println(nbElsupMoy + " eleves ont une note superieure a la moyenne.");
    }
}