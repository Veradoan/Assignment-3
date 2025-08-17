
package Lec3_Excercise;
import java. util.Scanner;
public class Bai9 {
    public static void main(String args[])
    {
        Scanner keyboard= new Scanner(System.in);
        System.out.print("Enter a integer number: ");
        int number=keyboard.nextInt();
        keyboard.nextLine();
        System.out.print("Enter a sentence: ");
        String sentence =keyboard.nextLine();
        System.out.println("Number: "+number);
        System.out.println("Sentence: "+sentence);
        
        
    }
}
