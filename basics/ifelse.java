public class ifelse {
    public static void main(String[] args) {
        int a = 18;
        if (a > 10)
            System.out.println("Hello");
        // so now when any time we have 3 variables
        int x = 9;
        int y = 12;
        int z = 15;
        if (x > y && x > z) {
            System.out.println(x);
        } else if (y > x && y > z) {
            System.out.println(y);
        } else {
            System.out.println(z);
        }
        // this is how we use the else if

        // ternary oprator so this is short from of the if and else statement 
        //taking ex of even and odd
        int n=4;
        int result = 0;
        result = n%2==0 ? 10 : 20;//ternary oprator for shorter if else control statements
        System.out.println(result+"if 10 then even and if 20 then odd");        
    }
}
