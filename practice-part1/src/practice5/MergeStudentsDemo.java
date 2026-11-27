package practice5;

public class MergeStudentsDemo {
    public static void main(String[] args) {
        Student[] firstGroup = {
                new Student(104, "Анна", 86.5),
                new Student(101, "Иван", 91.0)
        };
        Student[] secondGroup = {
                new Student(105, "Мария", 78.0),
                new Student(102, "Дмитрий", 94.5)
        };

        Student[] combined = Sorting.combineAndSort(firstGroup, secondGroup);

        System.out.println("Объединённый список, отсортированный по ID:");
        for (Student student : combined) System.out.println(student);
    }
}
