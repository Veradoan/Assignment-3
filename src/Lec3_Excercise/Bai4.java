
package Lec3_Excercise;
import java.util.Scanner;
public class Bai4 {
    public static void main(String args[])
    {
        Scanner keyboard = new Scanner(System.in);
       System.out.println("Enter two float number: ");
       System.out.print("Enter number1: ");
       float number1=keyboard.nextFloat();
        System.out.print("Enter number2: ");
       float number2=keyboard.nextFloat();
       
      
       System.out.println("Average of two float number: "+ (number1+number2)/2);
        
    }
                  
}
