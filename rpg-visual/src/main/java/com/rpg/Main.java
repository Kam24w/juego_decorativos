package com.rpg;

import com.rpg.server.*;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

/**
 * Punto de entrada: inicia el servidor HTTP embebido en el puerto 8080.
 *
 * Compilar y ejecutar:
 *   Linux/Mac : ./run.sh
 *   Windows   : run.bat
 */
public class Main {
    static final int PORT = 8080;

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/",          new FrontendHandler());
        server.createContext("/hero",      new HeroHandler());
        server.createContext("/catalogue", new CatalogueHandler());
        server.start();

        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║   ⚔  Constructor de Heroes RPG — Edicion Visual ║");
        System.out.println("║   Abrir -> http://localhost:" + PORT + "               ║");
        System.out.println("║   Presiona Ctrl+C para detener                ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
    }
}
