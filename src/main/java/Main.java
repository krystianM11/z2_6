import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Podaj temperaturę w stopniach Celsjusza: ");
        double celsius = input.nextDouble();

        
        double fahrenheit = celsius * 9 / 5 + 32;

        System.out.println(celsius + "°C to " + fahrenheit + "°F");

        input.close();
    }
}
