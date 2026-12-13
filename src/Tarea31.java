import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.Duration;
import java.util.Scanner;

public class Tarea31 {
    public static void main (String[] args) {
        
        HttpClient envio = HttpClient.newHttpClient();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame una url: ");
        String url = scanner.nextLine();

        HttpRequest creación = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .timeout(Duration.ofSeconds(4))
                .build();



        try {

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
