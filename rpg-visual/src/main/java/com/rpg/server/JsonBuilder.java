package com.rpg.server;

import java.util.List;
import java.util.Map;

/** Serializador JSON minimo: no requiere librerias externas */
public class JsonBuilder {

    public static String toJson(Object obj) {
        if (obj == null)                    return "null";
        if (obj instanceof String s)        return "\"" + escape(s) + "\"";
        if (obj instanceof Boolean || obj instanceof Number) return obj.toString();
        if (obj instanceof Map<?,?> map)    return mapToJson(map);
        if (obj instanceof List<?> list)    return listToJson(list);
        return "\"" + escape(obj.toString()) + "\"";
    }

    private static String mapToJson(Map<?,?> map) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<?,?> e : map.entrySet()) {
            if (!first) sb.append(",");
            sb.append("\"").append(escape(e.getKey().toString())).append("\":")
              .append(toJson(e.getValue()));
            first = false;
        }
        return sb.append("}").toString();
    }

    private static String listToJson(List<?> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(toJson(list.get(i)));
        }
        return sb.append("]").toString();
    }

    private static String escape(String s) {
        return s.replace("\\","\\\\").replace("\"","\\\"")
                .replace("\n","\\n").replace("\r","");
    }
}
