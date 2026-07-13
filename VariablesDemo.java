public class VariablesDemo {
    public static void main(String[] args) {
        int rollNo = 101;          // stack
        double marks = 92.5;       // stack
        char section = 'D';        // stack
        String name = "Ravi";      // ref -> heap
        boolean isPass = marks >= 40;

        System.out.println(name + " (" + rollNo + ")");
        System.out.println("Marks : " + marks);
        System.out.println("Pass : " + isPass);
    }
