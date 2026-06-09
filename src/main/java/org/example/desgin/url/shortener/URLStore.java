package org.example.desgin.url.shortener;

interface URLStore {
    void save(String shortCode, String longUrl);
    String find(String shortCode);
    String existsByLongUrl(String longUrl);
}