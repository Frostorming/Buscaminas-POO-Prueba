# Juego de Buscaminas en Consola (POO - Java)

Proyecto desarrollado en **Java (Eclipse IDE)** para la asignatura de **Programación Orientada a Objetos** de la Universidad Politécnica Salesiana. Implementa una versión en consola del clásico Buscaminas aplicando el patrón **MVC**, herencia, polimorfismo, manejo de excepciones, persistencia binaria y pruebas unitarias con **TDD (JUnit 5)**.

## Estructura del Proyecto

- `app`: Clase principal `Main.java` para iniciar el juego.
- `modelo`: Clases del dominio (`Interfaz`, `Casilla`, `Casilla_Mina`, `Casilla_Segura`, `Tablero`, `Jugador`, `Estado_Juego`).
- `vista`: Clase `Vista_Consola.java` para mostrar el tablero y leer entradas.
- `controlador`: Clase `Control_Juego.java` que coordina el flujo del juego y controla excepciones.
- `excepciones`: Excepción personalizada `Casilla_Descubierta.java`.
- `persistencia`: Interfaz `Archivo.java` y clase `Archivo_Binario.java` para guardar y cargar partidas.
- `test/modelo`: Pruebas unitarias en `Tablero_Test.java` (JUnit 5).

### Cómo Jugar

El tablero es de **10×10** (filas `A`–`J` y columnas `1`–`10`) con **10 minas ocultas**:

- `-` : Casilla cubierta.
- `V` : Espacio vacío seleccionado (sin minas alrededor; abre en cascada las casillas vecinas vacías).
- `1`–`8` : Cantidad de minas en las casillas adyacentes.
- `P` : Casilla marcada por el jugador como posible mina.
- `X` : Ubicación de una mina (revelada al finalizar si pierdes).

#### Opciones del Menú

1. **Descubrir casilla:** ingresa una coordenada como `B3` o `F8`.
2. **Marcar / Desmarcar posible mina:** coloca o quita la marca `P` (ejemplo: `D8`).
3. **Guardar partida:** guarda el avance en `partida_buscaminas.sav`.
4. **Cargar partida:** recupera la última partida guardada.
5. **Salir:** cierra el juego.
