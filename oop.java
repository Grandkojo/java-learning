public class oop {
    public static void main(String[] args) {

        // Student[] students = new Student();
        Student ernest = new Student(15, "Ernest Essien", 90.0);
        ernest.rno = 15;
        ernest.name = "Ernest Essien";
        ernest.marks = 90.0f;
        // ernest.changeName("Kojo OWusu");
        // ernest.greeting();
        // System.out.println(ernest.rno);
        // System.out.println(ernest.name);
        // System.out.println(ernest.marks);
        Student random = new Student(ernest);
        System.out.println(random.name);
    }

}

//create a class
class Student {
    int rno;
    String name;
    float marks;

    void greeting() {
        System.out.println("Hello! My name is " + this.name);
    }

    void changeName(String newName) {
        name = newName;
    }

    // public Student() {
    //     this.rno = 13;
    //     this.name = "Person";
    //     this.marks = 88.5f;

    // }

    public Student(int rno, String name, double marks) {
        this.rno = rno;
        this.name = name;
        this.marks = (float) marks;
    }

    //calling a  constructor from another constructor
    Student () {
        this(13, "default person", 100.0f);
    }

    Student (Student other) {
        this.name = other.name;
        this.rno = other.rno;
        this.marks = other.marks;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object is destroyed");
    }
} 
