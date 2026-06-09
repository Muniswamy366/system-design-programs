package org.example.desgin.library.management;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class AuthorSearch implements SearchStrategy {
    @Override
    public List<Book> search(Collection<Book> books, String query) {
        String q = query.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book b : books) {
            if (b.author.toLowerCase().contains(q)) results.add(b);
        }
        return results;
    }
}