package pl.example.library.repository;

import java.util.List;

import pl.example.library.domain.Loan;

public interface LoanRepository {

    void save(Loan loan);

    List<Loan> findAll();
}
