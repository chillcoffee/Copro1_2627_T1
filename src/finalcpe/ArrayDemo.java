
package finalcpe;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter a sentence: ");
        String sentence = scanner.nextLine();
        
        String words[] = sentence.split("o");
        System.out.println(words[4]);
        
        System.out.println("Enter size of array: ");
        int size = scanner.nextInt();
        int[] num = new int[size]; //empty array
//        int[] grades = {78, 90};
//        System.out.println(num[0]);
//        System.out.println(grades[1]);
        System.out.println("Empty array: ");
        for(int i=0; i<words.length; i++){
            System.out.println(words[i]);
        }
        
        for(int i=0; i<num.length; i++){
            System.out.print("Enter a number: ");
            num[i] = scanner.nextInt();
        }
        
        System.out.println("Array elements: ");
        for(int i=0; i<num.length; i++){
            System.out.print(num[i] +" ");
        }
        
        Arrays.sort(num);
        
        System.out.println("\nSorted Array elements: ");
        for(int i=0; i<num.length; i++){
            System.out.print(num[i] +" ");
        }
        System.out.println("");
//        num[2] = 23;
//        System.out.println(num[2] + 5);
    }
    
}
