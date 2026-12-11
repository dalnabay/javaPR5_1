public class StudentSortTest {
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].getIDNumber() > current.getIDNumber()) {
                students[j + 1] = students[j];
                j--;
            }

            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(104, "Ivan"),
            new Student(101, "Anna"),
            new Student(103, "Petr"),
            new Student(102, "Maria")
        };

        insertionSort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
