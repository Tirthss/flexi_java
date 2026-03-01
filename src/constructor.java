class Student{
    String name;
    int age;

    Student(String n ,int a){
        name = "Tirth";
        age = 20;

    }
    void display(){
        System.out.println("Name is " + name + " age is "+age);
    }
}

public class constructor {
    public static void main(String[] args){
        Student stu1 = new Student("Tirth",20);
        stu1.display();
    }
}
