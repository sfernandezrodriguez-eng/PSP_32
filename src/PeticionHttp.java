import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class PeticionHttp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce una URL (ej. https://www.google.es): ");
        String url = scanner.nextLine().trim();

        // Validar que la URL no esté vacía y tenga un esquema/host válido
        URI uri;
        try {
            uri = URI.create(url);
            if (uri.getScheme() == null || uri.getHost() == null) {
                System.err.println("Error: La URL está mal escrita o falta el protocolo (ej. https://).");
                scanner.close();
                return;
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Error: La URL no tiene un formato válido.");
            scanner.close();
            return;
        }

        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(Duration.ofSeconds(4))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
            int codigo = respuesta.statusCode();
            String cuerpo = respuesta.body();

            System.out.println("Código de estado: " + codigo);
            System.out.println("Significado: " + interpretarCodigo(codigo));
            System.out.println("Número de caracteres del cuerpo: " + cuerpo.length());

            if (codigo == 200) {
                Files.writeString(Path.of("pagina.html"), cuerpo, StandardCharsets.UTF_8);
                System.out.println("HTML guardado correctamente en pagina.html");
            }

        } catch (HttpTimeoutException e) {
            System.err.println("Error: Se agotó el tiempo de espera (4 segundos) al intentar obtener la respuesta.");
        } catch (IOException e) {
            System.err.println("Error de red o de escritura de fichero: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Error: La petición fue interrumpida.");
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println("Error inesperado al procesar la petición: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static String interpretarCodigo(int codigo) {
        if (codigo >= 200 && codigo < 300) {
            return "Éxito";
        } else if (codigo >= 300 && codigo < 400) {
            return "Redirección";
        } else if (codigo >= 400 && codigo < 500) {
            return "Error del cliente";
        } else if (codigo >= 500 && codigo < 600) {
            return "Error del servidor";
        } else {
            return "Código no estándar";
        }
    }
}