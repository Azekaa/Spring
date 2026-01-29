package Spring.Lecture1_Spring.SIS1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Info {

    @GetMapping("/api/info")
    public Map<String, Object> getInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("student", "Your Full Name");
        response.put("course", "Spring Framework");
        response.put("week", 1);
        return response;
    }
}
