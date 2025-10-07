package Loop;

import java.util.Scanner;

public class aRaiseToThePowerb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number a :");
        int a = sc.nextInt();
        System.out.print("Enter number b :");
        int b =sc.nextInt();
        int result = 1;
        for (int i=1 ; i<=b ; i++){
             result *= a;
        }
        System.out.print(a +" Raise to power " + b + " is :"+result);
    }
}
