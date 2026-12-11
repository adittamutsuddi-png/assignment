class Student {
    String name;
    int id;

    // Constructor
    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Student Name: " + name + ", ID: " + id);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aditta", 101);
        s1.display();
    }
}
