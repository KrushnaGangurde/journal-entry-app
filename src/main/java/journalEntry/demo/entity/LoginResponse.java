package journalEntry.demo.entity;

import lombok.Data;

@Data
public class LoginResponse {

        private Boolean isSuccessed;
        private String message;
        private Long userId;


}
