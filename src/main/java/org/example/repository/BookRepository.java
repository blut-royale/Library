package org.example.repository;

import org.example.Book;

public class BookRepository extends JpaRepository<Book, Long>{

    public BookRepository(Class<Book> entityClass) {
        super(entityClass);
    }

}
