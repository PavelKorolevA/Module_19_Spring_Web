package course.web.middle.time;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClockController {
    private final ClockShower clockShower;

    public ClockController(ClockShower clockShower) {
        this.clockShower = clockShower;
    }

    @GetMapping("/showtime")
    public String showTime() {
        return clockShower.showTime();
    }
}
