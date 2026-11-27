package practice5;

public class InsertionSortDemo {
    public static void main(String[] args) {
        Student[] students = {
                new Student(104, "Анна", 86.5),
                new Student(101, "Иван", 91.0),
                new Student(105, "Мария", 78.0),
                new Student(102, "Дмитрий", 94.5)
        };

        System.out.println("До сортировки:");
        for (Student student : students) System.out.println(student);

        Sorting.insertionSort(students);

        System.out.println("\nПосле сортировки по ID:");
        for (Student student : students) System.out.println(student);
    }
}
