public class switchh {
    public static void main(String[] args) {
        // when we have to print only output among the no of statements
        int n = 10;
        switch (n) {
            case 1:
                System.out.println("mon");
                break;// if break not used then the whre condn become true that onward all satements-->
                      // printed/executed

            case 2:
                System.out.println("tue");
                break;
            case 3:
                System.out.println("wed");
                break;
            case 4:
                System.out.println("thurs");
                break;
            case 5:
                System.out.println("fri");
                break;
            case 6:
                System.out.println("sat");
                break;
            case 7:
                System.out.println("sun");
                break;
            default:
                System.out.println("enter valid no");
                break;
        }
    }
}
