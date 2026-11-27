package practice5;

public class ComparableDemo {
    public static void main(String[] args) {
        Book[] books = {
                new Book("Мастер и Маргарита", "Михаил Булгаков"),
                new Book("Евгений Онегин", "Александр Пушкин"),
                new Book("Война и мир", "Лев Толстой")
        };
        Student[] students = {
                new Student(102, "Анна", 86.5),
                new Student(101, "Иван", 91.0)
        };

        // Один и тот же метод работает с разными типами Comparable.
        Sorting.insertionSort(books);
        Sorting.insertionSort(students);

        System.out.println("Книги:");
        for (Book book : books) System.out.println(book);
        System.out.println("\nСтуденты:");
        for (Student student : students) System.out.println(student);
    }
}
