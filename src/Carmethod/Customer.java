package Carmethod;

public class Customer {
    static void main() {
        Car Car1 = new Car() ;

        Car1.marka = "Audi" ;
        Car1.model = "RS 7 " ;
        Car1.year  = 2026 ;
        Car1.Starcar () ;
        System.out.println(Car1.marka + " " + Car1.model + " " + Car1.year);

        System.out.println("---------------------------------------------------");

        Car Car2 = new Car() ;

        Car2.marka = "BMW" ;
        Car2.model = "M3 compatiton CS" ;
        Car2.year  = 2026 ;
        Car2.Starcar () ;
        System.out.println(Car2.marka + " " + Car2.model + " " + Car2.year);
    }
}
