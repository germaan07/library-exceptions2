package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;

import java.util.List;

@Data
@AllArgsConstructor
@Log4j
public class Book {
   public String isbn;
   public String title;
   public String author;
   public List<String> genres;

   public void showInfo(){
       log.info("ISBN: " + isbn);
       log.info("TÍTULO: " + title);
       log.info("AUTOR: " + author);
       log.info("GÉNEROS: ");
       genres.forEach(log::info);
   }
}
