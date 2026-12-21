package com.hcl.securityday;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ApiController {
 @GetMapping("/api/health") public Map<String,String> health(){ return Map.of("status","UP"); }
 @GetMapping("/api/account") public Map<String,String> account(){ return Map.of("message","Authenticated account endpoint"); }
}
