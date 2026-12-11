public class forloop {
    public static void main(String[] args) {

        // here initialization condition and the increment and decrement done in simgle
        // round braces
        for (int i = 1; i < 5; i++) {
            System.out.println("Abhay khade " + i);
        }
        // nestead for loop
        for (int a = 1; a <= 5; a++) {
            System.out.println("DAY " + a);
            for (int b = 1; b <= 8; b++) {
                System.out.println("  " + (b + 8) + "-" + (b + 9));
            }
        }
    }
}
