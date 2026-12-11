class Human {
    private int age;
    private String name;

    // now we are making the constructor that is the default value for the variables of the Class
    public Human() {
        age = 18;
        name = "jhon";// ab agar maine koi value assign bhi nahi ki for the variables age and name
                      // then the value printed by default is 18 and jhon
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
}

public class constructor {
    public static void main(String[] args) {

        Human obj = new Human();
        System.out.println(obj.getName()+" : "+obj.getAge());
        //yahapar crunstructor se default value print ho gayi
        //now i am assgning value to the variable
        obj.setAge(30);
        obj.setName("abhay");
        System.out.println(obj.getName()+" : "+obj.getAge());
        //yaha pr dekho humne jo value di vahi print ho gayi

    }
}
