# Практическая работа №5 — сортировка и полиморфизм

## Задания

1. [InsertionSortDemo](src/practice5/InsertionSortDemo.java) — массив студентов сортируется вставками по номеру iDNumber.
2. [SortingStudentsByGPA](src/practice5/SortingStudentsByGPA.java) — компаратор студентов по убыванию итогового балла и быстрая сортировка. Запуск: [GpaSortDemo](src/practice5/GpaSortDemo.java).
3. [MergeStudentsDemo](src/practice5/MergeStudentsDemo.java) — объединение двух массивов студентов и сортировка слиянием по номеру iDNumber.
4. [Book](src/practice5/Book.java) — собственная реализация интерфейса Comparable: книги сравниваются по названию и автору. [ComparableDemo](src/practice5/ComparableDemo.java) сортирует книги и студентов одним универсальным методом.

Класс [Student](src/practice5/Student.java) также реализует Comparable: естественный порядок студентов задаётся номером iDNumber. [Sorting](src/practice5/Sorting.java) содержит обобщённые сортировки вставками и слиянием. Для сортировки по баллам используется отдельный Comparator, чтобы не менять естественный порядок студентов.

## Запуск

Нужен JDK 8 или новее. В IntelliJ IDEA откройте папку src как корень исходников и запустите один из классов с окончанием Demo.

Для PowerShell из корня репозитория:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem practice-part1/src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out practice5.InsertionSortDemo
java -cp out practice5.GpaSortDemo
java -cp out practice5.MergeStudentsDemo
java -cp out practice5.ComparableDemo
```

В заданиях используются демонстрационные данные, которые можно изменить в соответствующем классе Demo.
