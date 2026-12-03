
package finalcpe;

import java.util.Scanner;

public class Lab7String {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your birth month: ");
        String month = scanner.nextLine();
        String input = name + " "+month;
        char chars[] = input.toCharArray();
        byte b[] = new byte [chars.length]; //declare empty byte array
         boolean done = false;
        System.out.println("\nEntire String: "+input);

/*        String phrase = "";
        for(int i=0; i<chars.length; i++){
            phrase += chars[i];
        }
        System.out.println(phrase);
        String trimmed = phrase.trim();
        System.out.println(trimmed);
*/
        //while(!done){
            System.out.println("====================================================");
            System.out.println("\n1. String(char chars[])");
            System.out.println("2. String(char chars, int startIndex, int count)");
            System.out.println("3. String(byte b[])");
            System.out.println("4. String(byte b[], int startIndex, int count)");
            System.out.println("\nEnter which constructor would you like to use? ");
            int choice = scanner.nextInt(); scanner.nextLine();
            String newString = new String();
            char first;
            int startIndex = 0, count;



            switch(choice){
                case 1:
                    newString = new String(chars);
                    break;
                case 2:
                    System.out.print("What will be the first letter: ");
                    first = scanner.next().charAt(0);
                    System.out.print("How many number of letter will be copied: ");
                    count = scanner.nextInt(); scanner.nextLine();
                    
                    startIndex = input.indexOf(first);
//                    for(int i=0; i<chars.length; i++){
//                        if(chars[i] == first){
//                             startIndex = i;
//                             break;
//                        }
//
//                    }
                    newString = new String(chars, startIndex, count);
                    break;
                case 3:
                    for(int i=0; i<chars.length; i++){
                        b[i] = (byte) chars[i];
                    }
                    newString = new String(b);
                    break;
                case 4:
                    System.out.print("What will be the first letter: ");
                    first = scanner.next().charAt(0);
                    System.out.print("How many number of letter will be copied: ");
                    count = scanner.nextInt(); scanner.nextLine();
                    for(int i=0; i<chars.length; i++){
                        b[i] = (byte) chars[i];
                        if(chars[i] == first)
                            startIndex = i;
                    }
                    newString = new String(b, startIndex, count);
                    break;
                case 5:
                    done = true;
                default:
                    System.out.println("Invalid choice.");

            //}


        }
            System.out.println("\nThe new String will be: "+newString);
    }

}
