package org.example.desgin.url.shortener;

class ClickStats {
    final String shortCode;
    int totalClicks;
    final long createdAt;

    ClickStats(String shortCode) {
        this.shortCode = shortCode;
        this.totalClicks = 0;
        this.createdAt = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "ClickStats(" + shortCode + ", clicks=" + totalClicks + ")";
    }
}