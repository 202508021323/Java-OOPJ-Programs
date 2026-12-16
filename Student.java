
class Student {
    int rollNo = 101;
    String name = "Yamini";

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
