import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main
{
    public List<Student> readStudentsFromFile()
    {
        List<Student> students = new ArrayList<>(); // пустой список
        Student currentStudent = null; // переменная для хранения текущего студента

        // открываем файл из корневой папки
        try (BufferedReader reader = new BufferedReader(new FileReader("StudentBooks.txt")))
        {
            String line; // переменная для линии, которую считали из файла
            while ((line = reader.readLine()) != null)
            {
                if (line.trim().isEmpty()) continue;

                // разбиваем строку по |
                String[] parts = line.split("\\|");

                if (parts.length >= 2) {
                    // проверяем, что это строка со студентом (есть ФИО и группа)

                    if (parts.length == 2) {
                        // это строка со студентом
                        currentStudent = new Student(parts[0].trim(), parts[1].trim(), new ArrayList<>());
                        students.add(currentStudent);
                    } else if (parts.length == 4 && currentStudent != null) {
                        // это строка с книгой (Название, Автор, Год, Страницы)
                        try {
                            Book book = new Book(
                                    parts[0].trim(),
                                    parts[1].trim(),
                                    Integer.parseInt(parts[2].trim()),
                                    Integer.parseInt(parts[3].trim())
                            );
                            currentStudent.getBooks().add(book);
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка парсинга чисел: " + line);
                        }
                    }
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Ошибка: " + e.getMessage());
        }

        return students;
    }

    public void processStudentsWithStream(List<Student> students) {
        students.stream()
                // вывести каждого студента
                .peek(System.out::println)
                // получить для каждого студента список книг
                .map(Student::getBooks)
                // превращаем список списков в один поток книг
                .flatMap(List::stream)
                // убираем дубликаты (сравниваем по equals() и hashCode())
                .distinct()
                // фильтруем книги, оставляя только выпущенные после 2000 года
                .filter(book -> book.getYear() > 2000)
                // сортируем книги по количеству страниц
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                // ограничиваем стрим 3 элементами
                .limit(3)
                // получаем годы выпуска
                .map(Book::getYear)
                // метод короткого замыкания - findFirst()
                .findFirst()
                // выводим
                // .forEach(System.out::println);
                .ifPresentOrElse(
                year -> System.out.println("Год выпуска: " + year),
                () -> System.out.println("Книга после 2000 года не найдена")
        );
    }

    public static  void main(String[] args)
    {
        // через while и переменные
//        Main main = new Main();
//        List<Student> students = main.readStudentsFromFile();
//
//        System.out.println("Всего студентов: " + students.size());
//
//        for (Student student : students) {
//            System.out.println("Студент: " + student.getFio());
//            System.out.println("Группа: " + student.getGroup());
//            System.out.println("Книги:");
//            for (Book book : student.getBooks()) {
//                System.out.println(" - " + book.getTitle() + " / " +
//                        book.getAuthor() + " / " +
//                        book.getYear() + " г. / " +
//                        book.getPages() + " стр.");
//            }
//            System.out.println();
//        }

        // стрим
            Main main = new Main();
            List<Student> students = main.readStudentsFromFile();

        // Запускаем обработку через стримы
          main.processStudentsWithStream(students);
    }
}
