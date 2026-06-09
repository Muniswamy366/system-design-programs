package org.example.desgin.url.shortener;

import java.util.concurrent.atomic.AtomicLong;

class Base62Generator implements CodeGenerator {
    private static final String CHARS =
        "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final AtomicLong counter;

    Base62Generator(long start) {
        this.counter = new AtomicLong(start);
    }

    Base62Generator() {
        this(100000L);
    }

    @Override
    public String generate(String url) {
        long num = counter.incrementAndGet();
        return encode(num);
    }

    private String encode(long num) {
        if (num == 0) return String.valueOf(CHARS.charAt(0));
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(CHARS.charAt((int) (num % 62)));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}