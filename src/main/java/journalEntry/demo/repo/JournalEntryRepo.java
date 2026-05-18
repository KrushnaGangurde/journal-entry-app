package journalEntry.demo.repo;

import journalEntry.demo.entity.JournalEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JournalEntryRepo extends JpaRepository<journalEntry.demo.entity.JournalEntry, Long> {

    boolean existsByTitle(String title);
}
