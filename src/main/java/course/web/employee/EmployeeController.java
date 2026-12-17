package course.web.employee;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class EmployeeController {
    @GetMapping("/employees/{variable}")
    public Map<String, String> showPathVariable(@PathVariable("variable") String variable) {
        return Map.of("variable", variable);
    }

    @GetMapping("/employees")
    public Employee createEmployee(@RequestParam("name") String name, @RequestParam("sername") String surname) {
        if (name.isBlank() || surname.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя и фамилия обязательны.");
        }
        return new Employee(name.strip(), surname.strip());
    }
}
