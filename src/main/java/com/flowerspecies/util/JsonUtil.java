package com.flowerspecies.util;

import java.util.Map;
import java.util.stream.Collectors;

public final class JsonUtil {
    private JsonUtil() {
    }

    public static String labels(Map<String, Integer> data) {
        return data.keySet().stream()
                .map(JsonUtil::quote)
                .collect(Collectors.joining(",", "[", "]"));
    }

    public static String values(Map<String, Integer> data) {
        return data.values().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",", "[", "]"));
    }

    private static String quote(String value) {
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
}

