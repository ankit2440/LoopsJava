package Loop;

import java.util.Scanner;

public class ReverseANDitsSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        int sum = n;
        int rev = 0;
        while(n != 0){
            rev *= 10;
            rev += n%10;
            n /= 10;
        }
        System.out.println("Reverse of number is :"+rev);
        System.out.print("Sum of number and it's reverse is :");
        System.out.println(sum+rev);
    }
}


