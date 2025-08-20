package Assessment_01;

public class Student {

    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public void display(){
        System.out.println("Name: "+name+" RollNo: "+rollNo+" Marks: "+marks);
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student("pavithra",41,73.7);
        Student s2 = new Student("megana",22,98.5);

        s1.display();
        s2.display();
    }
}
