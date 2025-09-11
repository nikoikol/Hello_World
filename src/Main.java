import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;


public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        System.out.println("What is your name?");
        Scanner s = new Scanner(System.in);
        String name = s.nextLine();
        System.out.println("Hello, " + name + "!");
        File f = new File("Class.txt");
        s = new Scanner(f);
        String course = s.nextLine();
        System.out.println("Welcome to " + course + "!");
    }
}