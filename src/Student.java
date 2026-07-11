import java.util.List;

public class Student
{
    private String fio;
    private String group;
    private List<Book> books;

    // констуркторы
    public Student()
    {
    }

    public Student(String fio, String group, List<Book> books)
    {
        this.fio = fio;
        this.group = group;
        this.books = books;
    }


    // геттеры и сеттеры
    public String getFio()
    {
        return this.fio;
    }

    public void setFio(String fio)
    {
        this.fio = fio;
    }

    public String getGroup()
    {
        return this.group;
    }

    public void setGroup(String group)
    {
        this.group = group;
    }

    public List<Book> getBooks()
    {
        return this.books;
    }

    public void setBooks(List<Book> books)
    {
        this.books = books;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Студент: ").append(fio).append("\n");
        sb.append("Группа: ").append(group).append("\n");
        sb.append("Книги (").append(books.size()).append(" шт.):\n");
        for (int i = 0; i < books.size(); i++) {
            sb.append("  ").append(i + 1).append(". ").append(books.get(i)).append("\n");
        }
        return sb.toString();
    }
}
