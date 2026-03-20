package com.rpg.server;

import com.rpg.combat.Enemy;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class CatalogueHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange ex) throws IOException {
        Map<String,Object> cat = new LinkedHashMap<>();

        // Enemigos
        List<Map<String,Object>> enemies = new ArrayList<>();
        for (Enemy e : Enemy.CATALOGUE) {
            Map<String,Object> m = new LinkedHashMap<>();
            m.put("id", e.id); m.put("name", e.name); m.put("sprite", e.sprite);
            m.put("attack", e.attack); m.put("defense", e.defense); m.put("health", e.health);
            enemies.add(m);
        }
        cat.put("enemies", enemies);
        cat.put("armors",  arrayToList(HeroFactory.ARMORS,  new String[]{"id","name","defBonus","hpBonus"}));
        cat.put("weapons", arrayToList(HeroFactory.WEAPONS, new String[]{"id","name","atkBonus"}));
        cat.put("powers",  arrayToList(HeroFactory.POWERS,  new String[]{"id","name","atkBonus","manaBonus"}));
        cat.put("buffs",   arrayToList(HeroFactory.BUFFS,   new String[]{"id","name","atkBonus","defBonus","hpBonus"}));

        byte[] b = JsonBuilder.toJson(cat).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        ex.sendResponseHeaders(200, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
    }

    private List<Map<String,Object>> arrayToList(Object[][] arr, String[] keys) {
        List<Map<String,Object>> list = new ArrayList<>();
        for (Object[] row : arr) {
            Map<String,Object> m = new LinkedHashMap<>();
            for (int i = 0; i < keys.length; i++) m.put(keys[i], row[i]);
            list.add(m);
        }
        return list;
    }
}
