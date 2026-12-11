
class calculator {
    int num = 5;// this is stored in heap memory

    public static int add(int n1, int n2) {
        return n1 + n2;
    }
}

public class stackheap {
    public static void main(String[] args) {

        calculator obj = new calculator();
        calculator obj1 = new calculator();
        // if i changed the value of num from object obj1 then see what happen
        obj1.num = 8;
        // so as usually the 2 diffrent objects are created and the value of the num
        // store in heap memory changed only for obj1 that is the 2 distinct diffrent
        // object are created and the address value from heap is stored in method stack
        System.out.println(obj.num);
        System.out.println(obj1.num);

    }
}
