public class Question33 {
    public static void main(String[] args) {
        int[] numbers = {20, 55, 70, 50, 51, 10, 99};
        int count = 0;

        for (int number : numbers) {
            if (number > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50: " + count);
    }
}
