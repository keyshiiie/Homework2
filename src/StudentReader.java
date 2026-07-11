import java.io.*;

public class StudentReader
{

    // тест просто
    public void readStudentsFromFile()
    {
        try(FileReader reader = new FileReader("StudentBooks.txt"))
        {
            int c;
            while((c=reader.read())!=-1)
            {

                System.out.print((char)c);
            }
        }
        catch(IOException ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    public static void main(String[] args)
    {
        StudentReader reader = new StudentReader();
        reader.readStudentsFromFile();
    }
}
