
class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Raj", 85.5);
        Student s2 = new Student(102, "Amit", 90);

        s1.display();
        System.out.println();
        s2.display();
    }
}
