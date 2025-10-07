package Loop;

import java.util.Scanner;

public class DisplayAP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of term :");
        int n = sc.nextInt();
        System.out.print("AP is :");
         for( int i=2 ; i<=3*n-1 ; i+=3){
             System.out.print(i +" ");
         }


                    //OR

//        System.out.print("Enter first term : ");
//        int a = sc.nextInt();
//        System.out.print("Enter common difference : ");
//        int d=sc.nextInt() ;
//        for (int i =1; i<=n; i++){
//            System.out.print(a+" ");
//            a += d;
//        }

                  //For decreasing AP till positive number

//        System.out.print("AP is :");
//        for( int i=99 ; i>0 ; i-=4){
//            System.out.print(i +" ");
    }
}
