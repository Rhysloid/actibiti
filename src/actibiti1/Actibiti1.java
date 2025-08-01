
package actibiti1;
import java.util.Scanner;
public class Actibiti1 {

  
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);        String name = "loyd";
        int byear = 2004;
        System.out.println("Enter Your Name: ");
        name = sc.nextLine();
        System.out.println("Enter your birth year: ");
        byear = sc.nextInt();
         System.out.println("Hello "+name+" Your age is "+(2025-byear));
    }
    
}
