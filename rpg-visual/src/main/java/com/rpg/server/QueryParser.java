package com.rpg.server;

import java.util.HashMap;
import java.util.Map;

public class QueryParser {
    public static Map<String,String> parse(String query) {
        Map<String,String> map = new HashMap<>();
        if (query == null || query.isBlank()) return map;
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) map.put(kv[0].trim(), kv[1].trim());
        }
        return map;
    }
}
