package Core_Java;
import java.util.Scanner;
public class Demo083 {
    public static void main(String[] args) {
        String str; 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value:");
        str = sc.nextLine();
        char value = str.toLowerCase().charAt(0);
        if(value =='a'|| value == 'e' || value == 'i' || value == 'o' || value == 'u') 
            System.out.println("Vowel");
        else
            System.out.println("Consonant");
    }
}
