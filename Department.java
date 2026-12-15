
class Department {

    private int departmentId;
    private String departmentName;
    private String hodName;

    Department(int id, String name, String hod) {
        departmentId = id;
        departmentName = name;
        hodName = hod;
    }

    void displayDepartment() {
        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);
        System.out.println("HOD Name: " + hodName);
    }
}
