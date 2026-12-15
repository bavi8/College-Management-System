
class Staff extends Person {

    private String role;

    Staff(int id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    @Override
    void displayDetails() {
        System.out.println("Staff Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
    }
}
