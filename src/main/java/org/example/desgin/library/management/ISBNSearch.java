package org.example.desgin.library.management;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class ISBNSearch implements SearchStrategy {
    @Override
    public List<Book> search(Collection<Book> books, String query) {
        List<Book> results = new ArrayList<>();
        for (Book b : books) {
            if (b.isbn.equals(query)) results.add(b);
        }
        return results;
    }
}