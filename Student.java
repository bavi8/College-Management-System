
class Student extends Person {

    private String department;

    Student(int id, String name, String dept) {
        super(id, name);
        department = dept;
    }

    @Override
    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}
