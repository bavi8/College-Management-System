
class Marks {

    private int studentId;
    private int javaMark;
    private int sqlMark;
    private int pythonMark;

    Marks(int id, int java, int sql, int python) {
        studentId = id;
        javaMark = java;
        sqlMark = sql;
        pythonMark = python;
    }

    int calculateTotal() {
        return javaMark + sqlMark + pythonMark;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    void displayMarks() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Java: " + javaMark);
        System.out.println("SQL: " + sqlMark);
        System.out.println("Python: " + pythonMark);
        System.out.println("Total: " + calculateTotal());
        System.out.println("Average: " + calculateAverage());
    }
}
