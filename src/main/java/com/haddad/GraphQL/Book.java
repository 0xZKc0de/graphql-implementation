package com.haddad.GraphQL;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record Book(Integer id,
                   String name,
                   Integer pageCount
) {
    public static List<Book> books = Arrays.asList(
            new Book(1, "Test", 200),
            new Book(2, "Atomic habbits", 300),
            new Book(3, "DevOps", 265),
            new Book(4, "Crack the interview questions", 500),
            new Book(5, "System design", 543)
    );
}
