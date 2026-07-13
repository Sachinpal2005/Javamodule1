public class Student {
    int rollNo;
    String name;

    Student(int r, String n) {  
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " - " + name);
    }

    // Main method moved inside the Student class
    public static void main(String[] a) {
        Student s1 = new Student(101, "Asha");
        s1.display();           
    }
}
 class {
    
}
