package course.web.middle.employee;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeePathController {
    @GetMapping("/employees/{variable}")
    public Map<String, String> showPathVariable(@PathVariable("variable") String variable) {
        return Map.of("variable", variable);
    }
}
