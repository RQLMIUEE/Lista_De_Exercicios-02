import java.util.Locale;
import java.util.Scanner;

public class exc2_10{
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

   int h ,ho, mi, se;
    
        

        

 

        System.out.print("Digite a duração em segundos: ");
         h = sc.nextInt();

         ho = h /3600;
         mi = (h%3600)/60;
         se= h%60;


         System.out.printf("Duração: %02d:%02d:%02d\n", ho, mi, se);
    

     
      

 

     

        sc.close();
    }
}