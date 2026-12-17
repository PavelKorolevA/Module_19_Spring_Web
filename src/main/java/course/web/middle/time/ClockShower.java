package course.web.middle.time;

import org.springframework.stereotype.Service;

@Service
public class ClockShower {
    private final Clock clock;

    public ClockShower(Clock clock) {
        this.clock = clock;
    }

    public String showTime() {
        return clock.showTime();
    }
}
