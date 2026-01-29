package Spring.Lecture1_Spring.SIS1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Calculator {
    @PostMapping("/api/calculate")
    public CalculatorResponse calculate(@RequestBody CalculatorRequest request){
        int sum = request.a + request.b;
        return new CalculatorResponse(sum);
    }
}
