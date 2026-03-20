package com.rpg.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class FrontendHandler implements HttpHandler {

    private static final Map<String,String> MIME = Map.of(
        ".html", "text/html",
        ".css",  "text/css",
        ".js",   "application/javascript",
        ".png",  "image/png",
        ".ico",  "image/x-icon"
    );

    @Override
    public void handle(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/")) path = "/index.html";

        String resource = "/static" + path;
        try (InputStream is = getClass().getResourceAsStream(resource)) {
            if (is == null) { send404(ex); return; }
            byte[] bytes = is.readAllBytes();
            String ext   = path.contains(".") ? path.substring(path.lastIndexOf('.')) : ".html";
            String ct    = MIME.getOrDefault(ext, "application/octet-stream");
            ex.getResponseHeaders().set("Content-Type", ct);
            ex.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = ex.getResponseBody()) { os.write(bytes); }
        }
    }

    private void send404(HttpExchange ex) throws IOException {
        byte[] b = "404 Not Found".getBytes(StandardCharsets.UTF_8);
        ex.sendResponseHeaders(404, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
    }
}
