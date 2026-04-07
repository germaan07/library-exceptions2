package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import org.ies.tierno.exceptions.BookNotFoundException;
import org.ies.tierno.exceptions.MemberNotFoundException;

import java.util.Map;
import java.util.TreeSet;

@Data
@AllArgsConstructor
@Log4j
public class Library {
    public String name;
    public Map<String, Book> booksByIsbn;
    public Map<String, Member> membersByNif;
    public TreeSet<Loan> loans;

    public void showBooks(){
        booksByIsbn.values().forEach(Book::showInfo);
    }

    public void showPartners(){
        membersByNif.values().forEach(Member::showInfo);
    }

    public Book findBookByIsbn(String isbn) throws BookNotFoundException{
        return booksByIsbn.values().stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException(isbn));
    }

    public Member findMemberByNif(String nif) throws MemberNotFoundException {
        return membersByNif.values().stream()
                .filter(member -> member.getNif().equalsIgnoreCase(nif))
                .findFirst()
                .orElseThrow(() -> new MemberNotFoundException(nif));
    }

    public boolean memberHadLoan(String nif, String isbn) throws MemberNotFoundException, BookNotFoundException {
        findMemberByNif(nif);
        findBookByIsbn(isbn);

        return loans.stream()
                .filter(loan -> loan.findLoanByNifAndIsbn(nif, isbn))
                .findFirst().isEmpty();
    }
}
