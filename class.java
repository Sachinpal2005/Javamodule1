public class Student {
    int rollNo;
    String name;

    Student(int r, String n) {    // constructor
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " - " + name);
    }
}

public class Demo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Asha");
        s1.display();    // 101 - Asha
    }
} class {
    
}
