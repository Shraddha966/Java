public class NestedIfExample {
    public static void main(String[] args) {
        int number = 25;
        if (number > 0) {
            if (number % 2 == 0) {
                System.out.println("Positive Even number");
            } else {
                System.out.println("Positive Odd number");
            }
        }
    }
}
