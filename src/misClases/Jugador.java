/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package misClases;

/**
 *
 * @author motupe
 */
public class Jugador {
    private String nombre;
    private int vida;
    private int sanacionRestante;
    private String opcionPC;

    public Jugador(String nombre, int vidaInicial, int sanacionRestanteInicial) {
        this.nombre = nombre;
        this.vida = vidaInicial;
        this.sanacionRestante = sanacionRestanteInicial;
    }

    public String getOpcionPC() {
        return opcionPC;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getSanacionRestante() {
        return sanacionRestante;
    }

    public void usarSanacion() {
        if (sanacionRestante > 0) {
            vida += 100;
            sanacionRestante--;
        }
    }

    public void atacarDefender(int opcion, int poder) {
        if (opcion == 1) {
            // Ataque
            vida -= poder;
            opcionPC="ataque";
        } else if (opcion == 2) {
            // Defensa
             opcionPC="Defensa";
            vida += poder;
        }else{
             opcionPC="sanacion";
             sanacionRestante--;
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}
