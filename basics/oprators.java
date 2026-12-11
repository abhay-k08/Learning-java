public class oprators {
    public static void main(String[] args) {

        // Operators in Java: + - * / % += -= /= *= ++ --
        int a = 5;
        int b = 10;

        int c = a + b; // Addition: 15
        int d = a - b; // Subtraction: -5
        int e = a * b; // Multiplication: 50
        double f = (double) a / b; // Division: 0.5
        int g = a % b; // Modulus (remainder): 5

        System.out.println(c + " " + d + " " + e + " " + f + " " + g + " ");

        int h = a + 2;
        h = h + 2;
        System.out.println(h);
        // instead of this we can also write the shortcut h+=2 now we take look how it
        // works
        h += 2;// this is fast to write and simple in CSE
        System.out.println(h);
        h -= 2;
        h *= 5;
        h /= 15;// 45 divide by 15 is 3
        System.out.println(h);// now this all oprations done by short from

        // increment and decrement oprator
        int i = 9;
        i++;// post increment
        ++i;// pre increment
        System.out.println(i);
        // here vlue is 11 so j shows the value 11 and k shows the value 13
        int j = i++;// the older value is stored in the variable j
        int k = ++i;// the value store in varible is the after increment
        System.out.println(j + " " + k);
        // this is also same with the decrement oprators there is not any oprators like
        // // **

        // relational oprators
        int m = 10;
        int n = 50;

        boolean result = m > n;
        System.out.println(result);// the condition we given was not satisfied
        boolean result1 = m == n;
        System.out.println(result1);
        // as you can see here the relational oprartors how works so now we move how to
        // cheack more conditions at a time

        // logical oprators

        int o = 20;
        int p = 40;

        boolean result2 = m == n && o < p;
        System.out.println(result2);

        boolean result3 = m == n || o < p;
        System.out.println(result3);
        // this how youu write the more condition at a time and cheack at once LOGICALLY
    }
}
