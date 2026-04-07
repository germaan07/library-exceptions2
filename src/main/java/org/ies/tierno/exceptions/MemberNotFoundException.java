package org.ies.tierno.exceptions;

public class MemberNotFoundException extends Exception {
    public final String nif;

    public MemberNotFoundException(String nif) {
        super("No se ha encontrado ningún socio con el NIF: " + nif);
        this.nif = nif;
    }
}
