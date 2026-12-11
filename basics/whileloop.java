public class whileloop {
    public static void main(String [] args){
        int i =1;
        while(i<=10){
            System.out.println("HI"+i);
            i++;
        }
        System.out.println("this is the simple while loop");
        // this is the simple while loop 
        //also we use nested loop 
        int a =1;
        while(a<5){
            System.out.println("Abhay"+a);
            //but here i need to wite khade 2 time under each abhay 
            //nestead while
            int b=1;
            while(b<3){
                System.out.println("Khade"+b);
                b++;
            }
            a++;
        }
        System.out.println("this is the nested while loop");
    }
}
