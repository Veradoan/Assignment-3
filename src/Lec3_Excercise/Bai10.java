
package Lec3_Excercise;
import java.util.Scanner;
public class Bai10 {
    public static void main(String args[])
    {
        Scanner keyboard= new Scanner(System.in);
        keyboard.useDelimiter("##|\\n");
        System.out.println("Enter words separated by'##':");
        while(keyboard.hasNext())
        {
            System.out.println(keyboard.next());
        }
        keyboard.close();
    }
}
