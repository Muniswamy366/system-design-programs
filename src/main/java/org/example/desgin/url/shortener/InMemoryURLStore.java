package org.example.desgin.url.shortener;

import java.util.HashMap;
import java.util.Map;

class InMemoryURLStore implements URLStore {
    private final Map<String, String> shortToLong = new HashMap<>();
    private final Map<String, String> longToShort = new HashMap<>();

    @Override
    public void save(String shortCode, String longUrl) {
        shortToLong.put(shortCode, longUrl);
        longToShort.put(longUrl, shortCode);
    }

    @Override
    public String find(String shortCode) {
        return shortToLong.get(shortCode);
    }

    @Override
    public String existsByLongUrl(String longUrl) {
        return longToShort.get(longUrl);
    }
}