package misClases;

import java.util.Random;

public class Juego {

    private int vidaJugadorHumano;
    private int vidaJugadorPC;
    private int sanacionRestante;

    public Juego() {

        vidaJugadorHumano = 150;
        vidaJugadorPC = 150;
        sanacionRestante = 2;
    }

    public int poderAleatorio() {
        Random random = new Random();
        int poderHumano = random.nextInt(10) * 10 + 10; // Genera un número aleatorio entre 10 y 100
        return poderHumano;
    }

    public void ataqueJugadorHumano() {
        vidaJugadorPC -= poderAleatorio();
    }

    public void defensaJugadorHumano() {
        vidaJugadorHumano += poderAleatorio();
    }

    public void sanacionJugadorHumano() {
        if (sanacionRestante > 0) {
            System.out.println("Has usado una poción de sanacion. Recuperas 100 puntos de vida.");
            vidaJugadorHumano += 100;
            sanacionRestante--;
        } else {
            System.out.println("No tienes mas pociones de sanacion.");
        }
    }

    public void ataqueJugadorPC() {
        vidaJugadorHumano -= poderAleatorio();
    }

    public void defensaJugadorPC() {
        vidaJugadorPC += poderAleatorio();
    }

    public void sanacionJugadorPC() {
        if (sanacionRestante > 0) {
            System.out.println("Has usado una poción de sanacion. Recuperas 100 puntos de vida.");
            vidaJugadorPC += 100;
            sanacionRestante--;
        } else {
            System.out.println("No tienes mas pociones de sanacion.");
        }
    }

    public int getVidaJugadorHumano() {
        return vidaJugadorHumano;
    }

    public int getVidaJugadorPC() {
        return vidaJugadorPC;
    }

    public int getSanacionRestante() {
        return sanacionRestante;
    }
    public int aleatorioPC(){
        Random random = new Random();
        int opcionPC = random.nextInt(3) + 1;
        return opcionPC;
    }
    
}
