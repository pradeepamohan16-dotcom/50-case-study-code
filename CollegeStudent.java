class Person {
    void showPerson() {
        System.out.println("I am a Person");
    }
}

class Student extends Person {
    void showStudent() {
        System.out.println("I am a Student");
    }
}

class CollegeStudent extends Student {
    void showCollegeStudent() {
        System.out.println("I am a College Student");
    }

    public static void main(String[] args) {
        CollegeStudent cs = new CollegeStudent();
        cs.showPerson();
        cs.showStudent();
        cs.showCollegeStudent();
    }
}