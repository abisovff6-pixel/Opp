package Student;

public class Parents {
    static void main() {
        Student Student1 = new Student();
        Student1.name = "Zahra";
        Student1.grade = 100;
        Student1.graduating = true;
        System.out.println(Student1.name + " " + Student1.grade + " " + Student1.graduating);

        System.out.println("------------------------------------------------------");

        Student Student2 = new Student();
        Student2.name = "Farid";
        Student2.grade = 99;
        Student2.graduating = true;
        System.out.println(Student2.name + " " + Student2.grade + " " + Student2.graduating);

    }
}
