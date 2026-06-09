package org.example.desgin.url.shortener;

import java.util.HashMap;
import java.util.Map;

class Analytics {
    private final Map<String, ClickStats> data = new HashMap<>();

    void initTracking(String shortCode) {
        data.put(shortCode, new ClickStats(shortCode));
    }

    void recordClick(String shortCode) {
        ClickStats stats = data.get(shortCode);
        if (stats != null) stats.totalClicks++;
    }

    ClickStats getStats(String shortCode) {
        return data.get(shortCode);
    }
}