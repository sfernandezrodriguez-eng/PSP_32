# Inspector HTTP (`PeticionHttp.java`)

Programa en Java que realiza peticiones HTTP `GET` mediante `java.net.http.HttpClient` con un tiempo límite de 4 segundos, muestra información sobre el estado y el tamaño de la respuesta, guarda el contenido cuando el código es `200` y gestiona los errores habituales sin mostrar trazas de error.


## Funcionamiento
1. Solicita al usuario una URL por consola (por ejemplo, `https://www.google.es`).
2. Comprueba que la URL tenga formato válido, esquema (`http` o `https`) y *host*.
3. Envía una petición `GET` usando `HttpClient` con tiempo límite de **4 segundos** (tanto en conexión como en recepción de respuesta) y seguimiento de redirecciones normal.
4. Muestra por consola:
   - Código de estado HTTP.
   - Clasificación del código (`Éxito`, `Redirección`, `Error del cliente`, `Error del servidor` o `Código no estándar`).
   - Número de caracteres del cuerpo de la respuesta.
5. Si el código de estado es `200`, guarda el HTML recibido en `pagina.html` (codificación UTF-8).
6. Si la URL está mal escrita, no hay conexión o se superan los 4 segundos, muestra un mensaje de error claro por `System.err` sin terminar con *stack trace*.

## Capturas de ejecución
- **URL correcta (`200`)** (`https://www.google.es`): guarda el contenido en `pagina.html`.
  ![URL correcta 200](imagenes/Captura%20desde%202026-12-16%2008-37-14.png)
- **URL mal escrita** (`www.google.es` sin protocolo): muestra mensaje de error claro sin traza de error.
  ![URL mal escrita](imagenes/Captura%20desde%202026-12-16%2008-38-14.png)
- **Tiempo de espera agotado** (`https://httpbin.org/delay/6`): supera el límite de 4 segundos y avisa sin traza de error.
  ![Tiempo de espera agotado](imagenes/Captura%20desde%202026-12-16%2008-39-39.png)
- **URL inexistente (`404`)** (`https://example.com/no-existe`): muestra código `404` y `Error del cliente`.
  ![URL inexistente 404](imagenes/Captura%20desde%202026-12-16%2008-41-46.png)[cite: 3, 7, 8, 9, 11, 12]



## Declaración de uso de IA
- **Herramienta utilizada:** Gemini.
- **Para qué se usó:** entender mediante este y los ejemplos lo nuevo de http (no vine ese dia asiq eu no sabia como funcionaba del todo) y redactar este `README.md`.