
package finals_arrays;


public class MatrixDemo {
    public static void main(String[] args) {
        int evenMore[][] = new int[2][5];
        evenMore[0][2] = 6;
        evenMore[1][2] = 16;
        evenMore[1][3]= 21;
        
        for(int row = 0; row < 2; row++){
            for(int col = 0; col< 5; col++){
                System.out.print("evenMore["+row+"]["+col+"] = ");
                System.out.println(evenMore[row][col]);
            }
        }
        System.out.println("\n\nMatrix Form: ");
        for(int row = 0; row < 2; row++){
            for(int col = 0; col< 5; col++){
                if(evenMore[row][col]<10)
                    System.out.print(" ");
                System.out.print(evenMore[row][col] +" ");
            }
            System.out.println("");
        }
    }
    
}
