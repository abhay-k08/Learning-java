class computer {
    public void playMusic() {
        System.out.println("music playing....");
    }

    public String GetmeApen(int cost) {
        if (cost > 10)
            return "pen";
        return "nothing";
    }
}

class calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}
// the methid overloading done here for add of 2 parameters and also the 3 parameters

public class method {
    public static void main(String[] args) {
        computer obj = new computer();
        obj.playMusic();
        String str = obj.GetmeApen(2);
        System.out.println(str);
        calculator calc = new calculator(); 
        int result1 = calc.add(3, 5,9);
        System.out.println(result1);
    }
}
