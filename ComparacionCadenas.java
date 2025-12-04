import java.util.Scanner;

public class ComparacionCadenas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la primera cadena: ");
        String cad1 = sc.nextLine();

        System.out.print("Ingresa la segunda cadena: ");
        String cad2 = sc.nextLine();

        if (cad1.length() == cad2.length()) {
            System.out.println("Ambas cadenas tienen la MISMA longitud.");
        } else {
            System.out.println("Las cadenas NO tienen la misma longitud.");
        }

        if (cad1.equals(cad2)) {
            System.out.println("El contenido de las cadenas es IGUAL.");
        } else {
            System.out.println("El contenido de las cadenas es DIFERENTE.");
        }
    }
}
