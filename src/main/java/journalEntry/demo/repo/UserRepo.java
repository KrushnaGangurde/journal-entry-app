package journalEntry.demo.repo;

import journalEntry.demo.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmailAndPassword(String email, String password);

}
