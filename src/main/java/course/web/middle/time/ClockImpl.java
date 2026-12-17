package course.web.middle.time;

import java.time.OffsetDateTime;
import org.springframework.stereotype.Component;

@Component
public class ClockImpl implements Clock {
    @Override
    public String showTime() {
        return OffsetDateTime.now().toString();
    }
}
