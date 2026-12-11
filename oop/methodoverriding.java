class calc {
    public int add(int n1, int n2) {
        return n1 + n2;
    }
}

class advcalc extends calc {
    advcalc(){
        int a=1;
        System.out.println(a);
    }
    public int add(int n1, int n2) {
        return n1 + n2 + 1;
    }

}

public class methodoverriding {
    public static void main(String[] args) {
        advcalc obj = new advcalc();
        int r1 = obj.add(30, 40);
        System.out.println(r1);
    }

}
// aap yahapar dekh sakte ho ki dono class meain same methon humne banye hain
// par kya hua jiska object humne banya tha uski method frist execute ho gayi
// but which that which are similar