package course.web.easy.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class UserController {
    private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

    @PostMapping("/save")
    public ResponseEntity<String> printUser(@RequestBody User user) {
        if (user.name() == null || user.name().isBlank() || user.age() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Укажите имя и неотрицательный возраст.");
        }
        LOG.info("{}", user);
        return ResponseEntity.ok("Data saved successfully");
    }

    @GetMapping("/save")
    public ResponseEntity<User> sendUser() {
        return ResponseEntity.ok(new User("Petrov", 22));
    }
}
