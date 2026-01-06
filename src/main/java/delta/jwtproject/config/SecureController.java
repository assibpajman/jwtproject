package delta.jwtproject.config;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Delta
 *
 */
@RestController
@RequestMapping("/secure")
public class SecureController {
    @GetMapping("/greeter")
    public String userAccess() {
        return "Hello, World! From secured endpoint";
    }
}
