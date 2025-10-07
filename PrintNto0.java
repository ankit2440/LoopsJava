package Loop;

import java.util.Scanner;

public class PrintNto0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number :");
        int n = sc.nextInt();
        for( int i=n; i>0; i--){
            System.out.print(i+" ");
        }
    }
}
