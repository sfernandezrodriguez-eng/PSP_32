import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Scanner;

public class ComparadorServicios {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce la primera URL (ej. https://www.google.com): ");
        String url1 = scanner.nextLine().trim();

        System.out.print("Introduce la segunda URL (ej. https://www.bing.com): ");
        String url2 = scanner.nextLine().trim();

        // Un único HttpClient compartido para todas las peticiones
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        // Variables para guardar los resultados de la primera web
        boolean web1Ok = true;
        double media1Ms = 0.0;
        int caracteres1 = 0;

        // Validar URL 1
        URI uri1 = null;
        try {
            uri1 = URI.create(url1);
            if (uri1.getScheme() == null || uri1.getHost() == null) {
                System.err.println("La primera URL no es válida o le falta el protocolo (ej. https://).");
                web1Ok = false;
            }
        } catch (IllegalArgumentException e) {
            System.err.println("La primera URL tiene un formato incorrecto.");
            web1Ok = false;
        }

        // Hacer 3 peticiones a la primera web si la URL es válida
        if (web1Ok) {
            HttpRequest peticion1 = HttpRequest.newBuilder()
                    .uri(uri1)
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            long sumaNanos1 = 0;

            for (int i = 1; i <= 3; i++) {
                long inicio = System.nanoTime();
                try {
                    HttpResponse<String> respuesta = cliente.send(peticion1, HttpResponse.BodyHandlers.ofString());
                    long fin = System.nanoTime();
                    sumaNanos1 = sumaNanos1 + (fin - inicio);
                    caracteres1 = respuesta.body().length();
                } catch (HttpTimeoutException e) {
                    System.err.println("La primera web (" + url1 + ") tarda demasiado y superó los 4 segundos.");
                    web1Ok = false;
                    break;
                } catch (IOException e) {
                    System.err.println("La primera web (" + url1 + ") no responde (error de red: " + e.getMessage() + ").");
                    web1Ok = false;
                    break;
                } catch (InterruptedException e) {
                    System.err.println("La petición a la primera web fue interrumpida.");
                    Thread.currentThread().interrupt();
                    web1Ok = false;
                    break;
                } catch (Exception e) {
                    System.err.println("Error inesperado con la primera web: " + e.getMessage());
                    web1Ok = false;
                    break;
                }
            }

            if (web1Ok) {
                media1Ms = (sumaNanos1 / 3.0) / 1_000_000.0;
            }
        }

        // Variables para guardar los resultados de la segunda web
        boolean web2Ok = true;
        double media2Ms = 0.0;
        int caracteres2 = 0;

        // Validar URL 2
        URI uri2 = null;
        try {
            uri2 = URI.create(url2);
            if (uri2.getScheme() == null || uri2.getHost() == null) {
                System.err.println("La segunda URL no es válida o le falta el protocolo (ej. https://).");
                web2Ok = false;
            }
        } catch (IllegalArgumentException e) {
            System.err.println("La segunda URL tiene un formato incorrecto.");
            web2Ok = false;
        }

        // Hacer 3 peticiones a la segunda web si la URL es válida
        if (web2Ok) {
            HttpRequest peticion2 = HttpRequest.newBuilder()
                    .uri(uri2)
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            long sumaNanos2 = 0;

            for (int i = 1; i <= 3; i++) {
                long inicio = System.nanoTime();
                try {
                    HttpResponse<String> respuesta = cliente.send(peticion2, HttpResponse.BodyHandlers.ofString());
                    long fin = System.nanoTime();
                    sumaNanos2 = sumaNanos2 + (fin - inicio);
                    caracteres2 = respuesta.body().length();
                } catch (HttpTimeoutException e) {
                    System.err.println("La segunda web (" + url2 + ") tarda demasiado y superó los 4 segundos.");
                    web2Ok = false;
                    break;
                } catch (IOException e) {
                    System.err.println("La segunda web (" + url2 + ") no responde (error de red: " + e.getMessage() + ").");
                    web2Ok = false;
                    break;
                } catch (InterruptedException e) {
                    System.err.println("La petición a la segunda web fue interrumpida.");
                    Thread.currentThread().interrupt();
                    web2Ok = false;
                    break;
                } catch (Exception e) {
                    System.err.println("Error inesperado con la segunda web: " + e.getMessage());
                    web2Ok = false;
                    break;
                }
            }

            if (web2Ok) {
                media2Ms = (sumaNanos2 / 3.0) / 1_000_000.0;
            }
        }

        System.out.println();

        // Comparar solo si ambas respondieron
        if (web1Ok && web2Ok) {
            if (media1Ms <= media2Ms) {
                System.out.printf("La web más rápida ha sido: %s con una media de %.2f ms%n", url1, media1Ms);
            } else {
                System.out.printf("La web más rápida ha sido: %s con una media de %.2f ms%n", url2, media2Ms);
            }

            if (caracteres1 >= caracteres2) {
                System.out.println("La web con más contenido ha sido: " + url1 + " con " + caracteres1 + " caracteres");
            } else {
                System.out.println("La web con más contenido ha sido: " + url2 + " con " + caracteres2 + " caracteres");
            }
        } else if (web1Ok) {
            System.out.printf("Solo ha respondido %s (media de %.2f ms y %d caracteres). No se compara con la otra por no responder.%n",
                    url1, media1Ms, caracteres1);
        } else if (web2Ok) {
            System.out.printf("Solo ha respondido %s (media de %.2f ms y %d caracteres). No se compara con la otra por no responder.%n",
                    url2, media2Ms, caracteres2);
        } else {
            System.out.println("Ninguna de las dos webs ha respondido, por lo que no se puede realizar la comparación.");
        }

        scanner.close();
    }
}