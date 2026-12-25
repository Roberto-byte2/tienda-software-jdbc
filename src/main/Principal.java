package main;

import gui.Controlador;
import gui.Modelo;
import gui.Vista;

/**
 * Clase de entrada de la aplicación {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Instancia y conecta los componentes del patrón MVC (modelo, vista y
 * controlador) para iniciar la tienda de software con interfaz Swing.</p>
 */
public class Principal {

    /**
     * Punto de entrada de la ejecución.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Modelo modelo = new Modelo();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(modelo, vista);
    }
}