package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;

@Data
@AllArgsConstructor
@Log4j
public class Member {
    public String nif;
    public String name;
    public String surnames;
    public int numPartner;
    public int zipCode;

    public void showInfo(){
        log.info("NIF: " + nif);
        log.info("NOMBRE: " + name);
        log.info("SURNAME: " + surnames);
        log.info("NÚMERO DE SOCIO: " + numPartner);
        log.info("CÓDIGO POSTAL: " + zipCode);
    }
}
