package Student;
import java.util.Scanner ;
public class Method {
    static void main() {
    scannermethod();
    }

    static void scannermethod () {
        Scanner scanner = new Scanner(System.in) ;
        System.out.println("Student name");
        String name = scanner.nextLine();
        System.out.println("Student grade");
        int grade = scanner.nextInt();
        System.out.println("Student Graduating");
        boolean Graduating = scanner.nextBoolean();
    }
}
