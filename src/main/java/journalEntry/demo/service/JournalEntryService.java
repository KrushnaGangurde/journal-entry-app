package journalEntry.demo.service;

import journalEntry.demo.entity.EntryResponseEntity;
import journalEntry.demo.entity.JournalEntry;
import journalEntry.demo.entity.UserEntity;
import journalEntry.demo.repo.JournalEntryRepo;
import journalEntry.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepo repo;

    @Autowired
    UserRepo userRepo;

    public EntryResponseEntity addEntry(Long userId, JournalEntry entry){
        EntryResponseEntity response = new EntryResponseEntity();
        try {
            UserEntity user = userRepo.findById(userId).orElse(null);

            if(user == null){
                response.setSuccess(false);
                response.setMessage("User not found");
                return response;
            }

            entry.setUser(user); // 🔥 MOST IMPORTANT

            repo.save(entry);

            response.setSuccess(true);
            response.setMessage("Entry added successfully");

        } catch (Exception e){
            response.setSuccess(false);
            response.setMessage("Something went wrong");
        }

        return response;
    }

    public List<JournalEntry> getEntry() {
        return repo.findAll();
    }

    public JournalEntry getEntryById(Long id) {
       return repo.findById(id).orElse(null);
    }

    public EntryResponseEntity deleteEntry(Long id){
        EntryResponseEntity response = new EntryResponseEntity();

        if (repo.existsById(id)) {
            repo.deleteById(id);
            response.setSuccess(true);
            response.setMessage("Entry deleted successfully");
            return response;
        }
        response.setSuccess(false);
        response.setMessage("Entry Not Found :)");
        return response;

    }

    public String updateEntry(JournalEntry entry,Long id){
        JournalEntry newEntry = repo.findById(id).orElse(null);
      if(repo.existsById(id)){
          newEntry.setTitle(entry.getTitle());
          newEntry.setContent(entry.getContent());
          repo.save(newEntry);
          return "updated successfully";
      }
      return "entry not found";

    }
}