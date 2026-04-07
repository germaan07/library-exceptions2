package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Log4j
public class Loan implements Comparable<Loan>{
    public String isbn;
    public String nif;
    public LocalDate dateOfLoan;
    public LocalDate devolution;

    public boolean findLoanByNifAndIsbn(String fNif, String fIsbn){
        if (this.nif.equalsIgnoreCase(fNif)){
            return this.isbn.equalsIgnoreCase(fIsbn);
        }
        return false;
    }

    @Override
    public int compareTo(Loan loan) {
        var compare = dateOfLoan.compareTo(loan.dateOfLoan);
        if (compare == 0){
            compare = isbn.compareTo(loan.isbn);
            if (compare == 0){
                compare = nif.compareTo(loan.nif);
                if (compare == 0){
                    compare = devolution.compareTo(loan.devolution);
                }
            }
        }
        return compare;
    }
}
