import java.net.URL;
import java.util.Scanner;

public class Weather {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Прогноз погоды");

        while (true) {
            System.out.print("Введите город (или 'выход'): ");
            String city = scanner.nextLine();

            if (city.equalsIgnoreCase("выход")) {
                System.out.println("Всего доброго!");
                break;
            }

            if (city.trim().isEmpty()) {
                System.out.println("Введите название города: ");
                continue;
            }

            try {

                String renamedCity = city.replace(" ", "+");
                URL url = new URL("https://wttr.in/" + renamedCity + "?0");

                System.out.println(" Погода для города " + city);

                Scanner urlScanner = new Scanner(url.openStream());
                while (urlScanner.hasNextLine()) {
                    System.out.println(urlScanner.nextLine());
                }
                urlScanner.close();


            } catch (Exception e) {
                System.out.println("Что-то не так. Проверьте название города или подключение к интернету");
            }
        }
    }
}