 class Student{
    int rollno;
    String name;
    int marks;
}
public class arrofobj {
    public static void main(String [] args){
        Student s1 = new Student();//this we created the object 
        s1.rollno=1;
        s1.name="abhay";
        s1.marks=8;
        Student s2 = new Student();
        s2.rollno=1;
        s2.name="Sarvadnya";
        s2.marks=9;
        Student s3 = new Student();
        s3.rollno=1;
        s3.name="Yash";
        s3.marks=8;
        //this is we created the 3 objects and now we are creating array of that 
        
        Student students[] = new Student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        
        for (int i = 0;i<students.length;i++){
            System.out.println(students[i].rollno+"."+students[i].name+" : "+students[i].marks);
        }

    }
}
