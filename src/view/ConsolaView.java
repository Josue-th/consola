package view;

import controller.ContenidoController;
import model.*;

import java.io.IOException;
import java.util.Scanner;

/**
 * Vista de consola que gestiona la interacción con el usuario.
 * Cumple con el patrón MVC y el Principio de Responsabilidad Única (SRP).
 */
public class ConsolaView {
    private ContenidoController controller;
    private Scanner teclado;

    public ConsolaView() {
        this.controller = new ContenidoController();
        this.teclado = new Scanner(System.in);
    }

    /**
     * Lanza la interfaz de usuario y coordina el flujo del menú.
     */
    public void iniciar() {
        // Cargar datos guardados previamente en el CSV de forma automática
        try {
            controller.cargarDesdeArchivo();
            System.out.println("[Sistema] Datos históricos cargados con éxito desde contenidos.csv");
        } catch (IOException e) {
            System.out.println("[Aviso] No se encontró un archivo base o está corrupto. Iniciando sistema vacío: " + e.getMessage());
        }

        int opcion = 0;
        do {
            System.out.println("\n========================================");
            System.out.println("  SISTEMA DE GESTIÓN AUDIOVISUAL (MVC)  ");
            System.out.println("========================================");
            System.out.println("1. Registrar Película");
            System.out.println("2. Registrar Serie de TV (con Temporadas y Elenco)");
            System.out.println("3. Registrar Documental (con Investigador)");
            System.out.println("4. Mostrar Catálogo Completo");
            System.out.println("5. Guardar Cambios y Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(teclado.nextLine());
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Entrada inválida. Por favor, introduzca un número entero.");
            }
        } while (opcion != 5);
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarPelicula();
                break;
            case 2:
                registrarSerie();
                break;
            case 3:
                registrarDocumental();
                break;
            case 4:
                mostrarContenidos();
                break;
            case 5:
                guardarYSalir();
                break;
            default:
                System.out.println("[Error] Opción fuera de rango. Intente nuevamente.");
        }
    }

    private void registrarPelicula() {
        System.out.println("\n--- REGISTRO DE PELÍCULA ---");
        System.out.print("ID único: "); String id = teclado.nextLine();
        System.out.print("Título: "); String titulo = teclado.nextLine();
        System.out.print("Año de Publicación: "); int anio = Integer.parseInt(teclado.nextLine());
        System.out.print("Género: "); String genero = teclado.nextLine();
        System.out.print("Director: "); String director = teclado.nextLine();
        System.out.print("Duración (minutos): "); int duracion = Integer.parseInt(teclado.nextLine());

        Pelicula nuevaPelicula = new Pelicula(id, titulo, anio, genero, director, duracion);
        controller.agregarContenido(nuevaPelicula);
        System.out.println("¡Película añadida satisfactoriamente al catálogo local!");
    }

    private void registrarSerie() {
        System.out.println("\n--- REGISTRO DE SERIE DE TV ---");
        System.out.print("ID único: "); String id = teclado.nextLine();
        System.out.print("Título: "); String titulo = teclado.nextLine();
        System.out.print("Año de Publicación: "); int anio = Integer.parseInt(teclado.nextLine());
        System.out.print("Género: "); String genero = teclado.nextLine();

        SerieDeTV nuevaSerie = new SerieDeTV(id, titulo, anio, genero);

        // 1. Agregar Temporadas usando composición
        System.out.print("¿Cuántas temporadas tiene la serie?: ");
        int numTemporadas = Integer.parseInt(teclado.nextLine());
        for (int i = 1; i <= numTemporadas; i++) {
            System.out.print("  -> Cantidad de episodios para la Temporada " + i + ": ");
            int episodios = Integer.parseInt(teclado.nextLine());
            nuevaSerie.agregarTemporada(new Temporada(i, episodios));
        }

        // 2. Agregar Elenco de Actores usando composición
        System.out.print("¿Cuántos actores principales desea registrar en el elenco?: ");
        int numActores = Integer.parseInt(teclado.nextLine());
        for (int i = 1; i <= numActores; i++) {
            System.out.println("  [Actor #" + i + "]");
            System.out.print("  ID del Actor: "); String idActor = teclado.nextLine();
            System.out.print("  Nombre Completo: "); String nombreActor = teclado.nextLine();
            System.out.print("  Papel o Personaje principal: "); String papel = teclado.nextLine();
            nuevaSerie.agregarActor(new Actor(idActor, nombreActor, papel));
        }

        controller.agregarContenido(nuevaSerie);
        System.out.println("¡Serie de TV con sus componentes estructurada y guardada!");
    }

    private void registrarDocumental() {
        System.out.println("\n--- REGISTRO DE DOCUMENTAL ---");
        System.out.print("ID único: "); String id = teclado.nextLine();
        System.out.print("Título: "); String titulo = teclado.nextLine();
        System.out.print("Año de Publicación: "); int anio = Integer.parseInt(teclado.nextLine());
        System.out.print("Género: "); String genero = teclado.nextLine();
        System.out.print("Tema Principal: "); String tema = teclado.nextLine();

        // Agregar datos del Investigador a través de composición asociativa
        System.out.println("  [Datos del Investigador Responsable]");
        System.out.print("  ID del Investigador: "); String idInv = teclado.nextLine();
        System.out.print("  Nombre Completo: "); String nombreInv = teclado.nextLine();
        System.out.print("  Especialidad Científica/Histórica: "); String especialidad = teclado.nextLine();
        
        Investigador investigador = new Investigador(idInv, nombreInv, especialidad);
        Documental nuevoDocumental = new Documental(id, titulo, anio, genero, tema, investigador);
        
        controller.agregarContenido(nuevoDocumental);
        System.out.println("¡Documental registrado e indexado!");
    }

    private void mostrarContenidos() {
        System.out.println("\n========================================");
        System.out.println("     CATÁLOGO AUDIOVISUAL REGISTRADO     ");
        System.out.println("========================================");
        
        if (controller.getListaContenidos().isEmpty()) {
            System.out.println("El catálogo se encuentra vacío.");
        } else {
            // El polimorfismo actúa de manera directa invocando 'obtenerDetalles()'
            for (ContenidoAudiovisual contenido : controller.getListaContenidos()) {
                System.out.println(contenido.obtenerDetalles());
            }
        }
        System.out.println("========================================");
    }

    private void guardarYSalir() {
        try {
            controller.guardarEnArchivo();
            System.out.println("Sus datos han sido guardados");
            System.out.println("Finalizando ejecución del software...");
        } catch (IOException e) {
            System.out.println("[Crítico] No se pudieron salvar las colecciones al archivo CSV: " + e.getMessage());
        }
    }

    /**
     * Punto de entrada principal de la aplicación.
     */
    public static void main(String[] args) {
        new ConsolaView().iniciar();
    }
}