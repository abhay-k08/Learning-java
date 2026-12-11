class Human {
    private int age;
    private String name;
    // public human the constructor

    public Human() {
        age = 12;
        name = "jhon";
    }

    public Human(String name) {
        this.name = name;
    }

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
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

public class parameterisedconstructor {
    public static void main(String[] args) {
        Human obj=new Human();
        System.out.println(obj.getName()+" : "+obj.getAge());
        Human obj1 = new Human(30,"rahul");
        System.out.println(obj1.getName()+" : "+obj1.getAge());
        
    }
}
