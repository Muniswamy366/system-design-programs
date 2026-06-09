package org.example.desgin.library.management;

import java.util.Collection;
import java.util.List;

interface SearchStrategy {
    List<Book> search(Collection<Book> books, String query);
}