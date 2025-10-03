import java.util.Locale;
import java.util.Scanner;

public class exc2_3 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String n1, n2;
      
        Double media, i1, i2;

        System.out.println("Dados da primeira pessoa:");

        System.out.print(" Nome:\n-->\t");
        n1 = sc.nextLine();

        System.out.print(" Idade:\n-->\t");
        i1 = sc.nextDouble();
      

        System.out.println("Dados da segunda pessoa:");
        sc.nextLine();
        System.out.print(" Nome:\n-->\t");
        n2 = sc.nextLine();

        System.out.print(" Idade:\n-->\t");
        i2 = sc.nextDouble();

        media = (i1 + i2) / 2;

        System.out.printf("A media de %s e %s é de %.2f anos", n1, n2, media);

        sc.close();
    }
}