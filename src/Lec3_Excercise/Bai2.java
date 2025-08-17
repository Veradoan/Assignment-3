
package Lec3_Excercise;
import java.util.Scanner;
public class Bai2 {
    public static void main(String args[])
    {
         Scanner keyboard= new Scanner(System.in);
    System.out.print("Enter name: ");
    String name=keyboard.nextLine();
    System.out.print("Enter age: ");
    int age=keyboard.nextInt();
    System.out.println("Hello " + name+ ","+ "you are "+age+ " year old.");
    }
            
    
}