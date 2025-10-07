package Loop;

import java.util.Scanner;

public class DisplayGP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of term :");
        int n = sc.nextInt();
//        System.out.print("AP is :");
        System.out.print("Enter first term : ");
        int a = sc.nextInt();
        System.out.print("Enter increment multiole : ");
        int d=sc.nextInt() ;
        System.out.print("AP is :");
        for (int i =1; i<=n; i++){
            System.out.print(a+" ");
            a *= d;
    }
    }

}
