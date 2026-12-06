# La cena de los filósofos

Tarea 7 de Programación de Servicios y Procesos (2.º DAM).

Solución en Java del problema de la cena de los filósofos usando `java.util.concurrent.Semaphore`:

- Cada palillo es un `Semaphore(1, true)`.
- Un semáforo "camarero" con N-1 permisos evita el interbloqueo.
- Los semáforos son justos (`true`), así se evita la inanición.

Para ejecutarlo, abrir el proyecto en IntelliJ y ejecutar `Principal.java`.

La memoria es el archivo `PSP_T7_Mitchell_Bocero_Sergio.pdf`.
