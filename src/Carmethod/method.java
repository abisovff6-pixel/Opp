package Carmethod;

import java.util.Scanner ;

public class method {
    static void main() {
        scannermethod () ;

    }
    public static void scannermethod () {
        Scanner in = new Scanner(System.in) ;
        System.out.println("Enter car marka");
        String marka = in.nextLine();
        System.out.println("Enter car model");
        String model = in.nextLine() ;
        System.out.println("Enter car year");
        int year = in.nextInt() ;

    }


}
