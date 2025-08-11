package ex.Ciclabile;

public class Main {
    public static void main(String[] args) {
        Ciclabile test1 = new Ciclabile(new int[] { 1, 2, 3, 8, 9, 14 });

        System.out.println(test1.getNextElement());

        System.out.println(test1.getNextElement());

        while (test1.hasMoreElements()) {
            System.out.println("Next element : " + test1.getNextElement());
        }

        System.out.println("There are no more elements.");
    }

}
