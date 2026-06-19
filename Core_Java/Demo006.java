package Core_Java;

import java.util.*;

class Demo006{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter username: ");
            String id = sc.next();
            System.out.print("Enter password: ");
            String pass = sc.next();
            if((id.equals("Swaroop")) && (pass.equals("Swaroop_123"))){
                System.out.println("Hello Swaroop, You are welcome ");
                
            }else{
                System.out.println("credentials does not match. Please try again.");
            }
        }
    }
}