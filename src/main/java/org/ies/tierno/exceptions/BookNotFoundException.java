package org.ies.tierno.exceptions;

public class BookNotFoundException extends Exception {
    public final String isbn;

    public BookNotFoundException(String isbn) {
        super("No se ha encontrado el libro con el ISBN: " + isbn);
        this.isbn = isbn;
    }
}
