
package finals_arrays;

import java.util.Scanner;

public class ArrayDemo {
    
    public static void main(String[] args) {
        /*
        Create a program that will save your
        top 3 favorite classmates in an array.
        */
        Scanner scanner = new Scanner(System.in);
        String fave[]= new String[3];
        
        for(int i=0; i<fave.length; i++){
            System.out.print("Enter your name: ");
            fave[i] = scanner.nextLine();
        }
        System.out.println("\nMy top classmates: ");
        for(int i=0; i<fave.length; i++){
            System.out.println(fave[i]);
        }
        
    }
    
}
