package Core_Java;
import java.util.Scanner;
public class Pdemo003 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the 3 digits: ");
        int a= sc.nextInt();
        int b =sc.nextInt();
        int c = sc.nextInt();
        if(a>b&&a>c){
            System.out.println("a is greter than b and c");
        }else if (b>a&&b>c){
            System.out.println("b is greater than a and c");
        }else if (c>a&&c>b){
            System.out.println("c is greater than a and b");
        }else{
            System.out.println("all are equal");
        }
        sc.close();
    }
}
