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

## Instalación y Ejecución en Eclipse IDE

1. Clona o descarga este repositorio:
   ```bash
   git clone [https://github.com/Frostorming/Buscaminas-POO-Prueba.git](https://github.com/Frostorming/Buscaminas-POO-Prueba.git)
