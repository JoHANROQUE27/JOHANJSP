package Prueba;

import java.util.Random;
import java.util.Scanner;

public class PruebaOK {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int vidaJugadorHumano = 150;
        int vidaJugadorPC = 150;
        int sanacionRestante = 2;
        System.out.println("¡Bienvenido al juego Jugador Humano VS Jugador PC!");

        while (vidaJugadorHumano > 0 && vidaJugadorPC > 0) {
            System.out.println("Turno del Jugador Humano:");
            System.out.println("1. Ataque");
            System.out.println("2. Defensa");
            System.out.println("3. Sanacion");
            System.out.print("Elige tu opcion (1/2/3): ");

            int opcionHumano = scanner.nextInt();
            // Validar la opción del jugador humano
            if (opcionHumano < 1 || opcionHumano > 3) {
                System.out.println("Opcion invalida. Elige 1, 2 o 3.");
                continue;
            }

            int poderHumano = random.nextInt(10) * 10 + 10; // Genera un número aleatorio entre 10 y 100

            // Acciones del jugador humano
            switch (opcionHumano) {
                case 1: // Ataque
                    System.out.println("Has atacado al Jugador PC con un poder de " + poderHumano);
                    vidaJugadorPC -= poderHumano;
                    break;
                case 2: // Defensa
                    System.out.println("Te has defendido con un poder de " + poderHumano);
                    vidaJugadorHumano += poderHumano;
                    break;
                case 3: // Sanación
                    if (sanacionRestante > 0) {
                        System.out.println("Has usado una poción de sanacion. Recuperas 100 puntos de vida.");
                        vidaJugadorHumano += 100;
                        sanacionRestante--;
                    } else {
                        System.out.println("No tienes mas pociones de sanacion.");
                    }
                    break;
            }

            // Turno del Jugador PC
            int opcionPC = random.nextInt(3) + 1; // 1: Ataque, 2: Defensa, 3: Sanación
            int poderPC = random.nextInt(10) * 10 + 10;
            switch (opcionPC) {
                case 1: // Ataque
                    System.out.println("El Jugador PC te ataca con un poder de " + poderPC);
                    vidaJugadorHumano -= poderPC;
                    break;
                case 2: // Defensa
                    System.out.println("El Jugador PC se defiende con un poder de " + poderPC);
                    vidaJugadorPC += poderPC;
                    break;
                case 3: // Sanación
                    System.out.println("El Jugador PC usa una poción de sanacion. Recupera 100 puntos de vida.");
                    vidaJugadorPC += 100;
                    break;
            }

            // Mostrar el estado actual
            System.out.println("Estado actual:");
            System.out.println("Vida del Jugador Humano: " + vidaJugadorHumano);
            System.out.println("Vida del Jugador PC: " + vidaJugadorPC);
            System.out.println();
        }
        // Determinar el ganador
        if (vidaJugadorHumano <= 0 && vidaJugadorPC <= 0) {
            System.out.println("Empate.");
        } else if (vidaJugadorHumano <= 0) {
            System.out.println("¡El Jugador PC gana!");
        } else {
            System.out.println("¡El Jugador Humano gana!");
        }

        scanner.close();
    }

}
