class Student {
    int id;
    String name;

    Student() {
        id = 1;
        name = "Arun";
    }

    Student(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.print(id + " " + name);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(2, "Kumar");

        s1.display();
        System.out.println();
        s2.display();
    }
}