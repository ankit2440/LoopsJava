package Loop;

import java.util.Scanner;

public class FcatorialofNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int fact=1;
        for(int i=n ; i>0 ; i--){
            fact *= i;
        }
        System.out.print("Factorial is :"+fact);
    }
}
