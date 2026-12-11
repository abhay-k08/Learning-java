public class stringbufferr {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Navin ");
        sb.append("Reddy");
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.insert(0, " Java ");
        System.out.println(sb);
        sb.insert(6, " java ");
        System.out.println(sb);
        // this all are the methodes of the string buffer used to diffrent purposes and
        // this is how you can make any string mutable

    }
}
