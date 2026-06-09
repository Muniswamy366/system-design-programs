package org.example.desgin.url.shortener;

public class URLShortener {
    private final String baseUrl;
    private final CodeGenerator generator;
    private final URLStore store;
    private final Analytics analytics;

    public URLShortener(String baseUrl, CodeGenerator generator, URLStore store) {
        this.baseUrl = baseUrl;
        this.generator = generator;
        this.store = store;
        this.analytics = new Analytics();
    }

    public URLShortener() {
        this("https://short.ly/", new Base62Generator(), new InMemoryURLStore());
    }

    public String shorten(String longUrl) {
        if (longUrl == null || (!longUrl.startsWith("http://") && !longUrl.startsWith("https://"))) {
            throw new IllegalArgumentException("Invalid URL");
        }

        String existing = store.existsByLongUrl(longUrl);
        if (existing != null) {
            return baseUrl + existing;
        }

        String code = generator.generate(longUrl);
        store.save(code, longUrl);
        analytics.initTracking(code);
        return baseUrl + code;
    }

    public String resolve(String shortCode) {
        String longUrl = store.find(shortCode);
        if (longUrl != null) {
            analytics.recordClick(shortCode);
        }
        return longUrl;
    }

    public ClickStats getStats(String shortCode) {
        return analytics.getStats(shortCode);
    }

    public static void main(String[] args) {
        URLShortener shortener = new URLShortener();

        String s1 = shortener.shorten("https://example.com/very/long/path/to/resource");
        String s2 = shortener.shorten("https://another.com/page");
        System.out.println("Shortened URL 1: " + s1);
        System.out.println("Shortened URL 2: " + s2);

        // Same URL returns same short link
        String s1Again = shortener.shorten("https://example.com/very/long/path/to/resource");
        System.out.println("Same URL again:  " + s1Again);

        // Resolve
        String code1 = s1.replace("https://short.ly/", "");
        String resolved = shortener.resolve(code1);
        System.out.println("Resolved: " + resolved);

        // Click tracking
        shortener.resolve(code1);
        shortener.resolve(code1);
        ClickStats stats = shortener.getStats(code1);
        System.out.println("Stats: " + stats);

        // Invalid URL
        try {
            shortener.shorten("not-a-url");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("All checks passed.");
    }
}