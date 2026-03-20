package com.rpg.server;

import com.rpg.combat.CombatSimulator;
import com.rpg.combat.Enemy;
import com.rpg.model.Hero;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class HeroHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange ex) throws IOException {
        Map<String,String> p = QueryParser.parse(ex.getRequestURI().getQuery());
        Hero hero = HeroFactory.build(p);

        Map<String,Object> resp = new LinkedHashMap<>();
        resp.put("name",        hero.getName());
        resp.put("attack",      hero.getAttack());
        resp.put("defense",     hero.getDefense());
        resp.put("health",      hero.getHealth());
        resp.put("mana",        hero.getMana());
        resp.put("description", hero.getDescription());
        resp.put("skin",        hero.getSkin());
        resp.put("equipment",   hero.getEquipment());

        // Combate opcional
        if (p.containsKey("enemy")) {
            try {
                int ei = Integer.parseInt(p.get("enemy"));
                List<Map<String,Object>> events = CombatSimulator.simulate(hero, ei);
                resp.put("combatEvents", events);
                // Adjunta el catalogo de enemigos para la interfaz
                List<Map<String,Object>> cats = new ArrayList<>();
                for (Enemy e : Enemy.CATALOGUE) {
                    Map<String,Object> em = new LinkedHashMap<>();
                    em.put("id", e.id); em.put("name", e.name); em.put("sprite", e.sprite);
                    em.put("attack", e.attack); em.put("defense", e.defense); em.put("health", e.health);
                    cats.add(em);
                }
                resp.put("enemies", cats);
            } catch (NumberFormatException ignored) {}
        }

        send(ex, JsonBuilder.toJson(resp), 200, "application/json");
    }

    private void send(HttpExchange ex, String body, int code, String ct) throws IOException {
        byte[] b = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", ct + "; charset=utf-8");
        ex.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        ex.sendResponseHeaders(code, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
    }
}
