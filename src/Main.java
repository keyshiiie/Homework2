import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main
{
    public List<Student> readStudentsFromFile()
    {
        List<Student> students = new ArrayList<>();
        Student currentStudent = null;
        
        try (BufferedReader reader = new BufferedReader(new FileReader("StudentBooks.txt")))
        {
            String line; 
            while ((line = reader.readLine()) != null)
            {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");

                if (parts.length >= 2) 
                {

                    if (parts.length == 2) 
                    {
                        currentStudent = new Student(parts[0].trim(), parts[1].trim(), new ArrayList<>());
                        students.add(currentStudent);
                    } 
                    else if (parts.length == 4 && currentStudent != null) 
                    {
                        try 
                        {
                            Book book = new Book(
                                    parts[0].trim(),
                                    parts[1].trim(),
                                    Integer.parseInt(parts[2].trim()),
                                    Integer.parseInt(parts[3].trim())
                            );
                            currentStudent.getBooks().add(book);
                        } 
                        catch (NumberFormatException e) 
                        {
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

    public void processStudentsWithStream(List<Student> students) 
    {
        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                // .forEach(System.out::println);
                .ifPresentOrElse(
                year -> System.out.println("Год выпуска: " + year),
                () -> System.out.println("Книга после 2000 года не найдена")
        );
    }

    public static  void main(String[] args)
    {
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

          Main main = new Main();
          List<Student> students = main.readStudentsFromFile();
          main.processStudentsWithStream(students);
    }
}
