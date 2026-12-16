# Comparador de Servicios (`ComparadorServicios.java`)

Programa en Java que solicita dos URLs por consola y las compara enviando 3 peticiones HTTP `GET` a cada una mediante un único `java.net.http.HttpClient` con tiempo límite de 4 segundos, midiendo el tiempo medio de respuesta en milisegundos con `System.nanoTime()`, calculando el tamaño del cuerpo en caracteres y excluyendo de la comparación las webs que no respondan sin mostrar trazas de error (*stack traces*).

## Requisitos
- **JDK** compatible con `java.net.http.HttpClient` (Java 11 o superior).
- Conexión a internet para consultar URLs remotas.

## Compilación y ejecución
Desde una terminal en la carpeta donde esté `ComparadorServicios.java`:

```bash
javac ComparadorServicios.java
java ComparadorServicios
```

## Funcionamiento
1. Pide al usuario dos URLs distintas por consola (por ejemplo, `https://www.google.com` y `https://www.bing.com`).
2. Crea un único `HttpClient` compartido para todas las peticiones con tiempo límite de conexión de 4 segundos y seguimiento normal de redirecciones.
3. Comprueba el formato de cada URL (esquema y *host*) y realiza **3 peticiones `GET`** a cada web con tiempo límite de 4 segundos por petición, midiendo cada duración con `System.nanoTime()`.
4. Calcula el **tiempo medio en milisegundos** y obtiene el **tamaño del cuerpo de la respuesta en caracteres**.
5. Si ambas webs responden correctamente, muestra por consola:
    - `La web más rápida ha sido: [URL] con una media de [X] ms`
    - `La web con más contenido ha sido: [URL] con [X] caracteres`
6. Si alguna web no responde (URL mal escrita, error de red o *timeout*), lo indica con un mensaje claro y **no la tiene en cuenta** en la comparación, sin mostrar *stack trace*.

## Capturas de ejecución
- **Dos webs que funcionan** (`https://www.google.com` y `https://www.bing.com`): muestra la más rápida y la de mayor contenido.
  ![Dos webs funcionando](imagenes/captura1.png)
- **Una web que no responde** (`https://noexiste.invalid`): avisa del fallo y excluye esa web de la comparación.
  ![Web que no responde](imagenes/sintitulo2.png)

## Declaración de uso de IA
- **Herramienta utilizada:** Gemini.
- **Para qué se usó:** estructurar la comparación entre dos webs con `HttpClient`, medir tiempos con `System.nanoTime()`, manejar errores sin *stack trace*, simplificar la lógica con `if / else` y redactar este `README.md`.
- **Qué se revisó o cambió:** *(indica aquí si ajustaste algún mensaje, formato de decimales o captura en tu entorno)*.