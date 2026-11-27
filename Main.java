public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("S1001", "Ahmed", 20, 65, 70, 55);
        Student s2 = new Student("S1002", "Sara", 21, 40, 45, 35);

        s1.displayInformation();
        System.out.println("---------------------");
        s2.displayInformation();
    }
}
