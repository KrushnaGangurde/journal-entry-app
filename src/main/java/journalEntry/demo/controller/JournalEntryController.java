package journalEntry.demo.controller;

import journalEntry.demo.entity.EntryResponseEntity;
import journalEntry.demo.entity.JournalEntry;
import journalEntry.demo.repo.JournalEntryRepo;
import journalEntry.demo.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService service;
    @Autowired
    private JournalEntryRepo repo;


    @GetMapping
    public ResponseEntity<List<JournalEntry>> getEntry(){
        return new ResponseEntity<>(service.getEntry(), HttpStatus.OK);
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<JournalEntry> getEntryById(@RequestParam Long id){
        if(repo.existsById(id)){
            return new ResponseEntity<>(service.getEntryById(id), HttpStatus.OK);

        }else{
            return new ResponseEntity<>(service.getEntryById(id), HttpStatus.NOT_FOUND);

        }
    }


    @PostMapping("/add-entry/{userId}")
    public ResponseEntity<EntryResponseEntity> addEntry(@RequestBody JournalEntry entry, @PathVariable Long userId) {
        if (repo.existsByTitle(entry.getTitle())) {
            EntryResponseEntity response = new EntryResponseEntity();
            response.setSuccess(false);
            response.setMessage("Entry with this title already exists");
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(service.addEntry(userId, entry), HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<EntryResponseEntity> deleteEntry(@RequestParam Long id){
        if(repo.existsById(id)){
            return new ResponseEntity<>(service.deleteEntry(id),HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity<>(service.deleteEntry(id),HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping
    public ResponseEntity<String> updateEntry(@RequestBody JournalEntry entry, @RequestParam Long id){
        if(repo.existsById(id)){
        return new ResponseEntity<>(service.updateEntry(entry,id),HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>(service.updateEntry(entry,id),HttpStatus.NOT_FOUND);
        }
    }
}