package com.hcl.securityday;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ApiController {
 @GetMapping("/api/health") public Map<String,String> health(){ return Map.of("status","UP"); }
 @GetMapping("/api/admin/reports") public Map<String,String> reports(){ return Map.of("message","ADMIN reports"); }
 @GetMapping("/api/student/profile") public Map<String,String> profile(){ return Map.of("message","STUDENT profile"); }
}
