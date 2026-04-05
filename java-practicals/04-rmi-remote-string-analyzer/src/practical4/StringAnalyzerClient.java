package practical4;

import java.rmi.Naming;
import java.util.Scanner;

public class StringAnalyzerClient {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            StringAnalyzer analyzer = (StringAnalyzer) Naming.lookup("rmi://localhost/StringAnalyzerService");

            System.out.print("Enter a string: ");
            String input = scanner.nextLine();

            System.out.println("Vowel count: " + analyzer.countVowels(input));
            System.out.println("Word count: " + analyzer.countWords(input));
            System.out.println("Reversed string: " + analyzer.reverse(input));
        } catch (Exception exception) {
            System.out.println("Client error: " + exception.getMessage());
        }
    }
}
