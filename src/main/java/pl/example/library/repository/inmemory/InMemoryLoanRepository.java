package pl.example.library.repository.inmemory;

import java.util.ArrayList;
import java.util.List;

import pl.example.library.domain.Loan;
import pl.example.library.repository.LoanRepository;

public final class InMemoryLoanRepository implements LoanRepository {

    private final List<Loan> loans = new ArrayList<>();

    @Override
    public void save(Loan loan) {
        loans.add(loan);
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans);
    }
}
