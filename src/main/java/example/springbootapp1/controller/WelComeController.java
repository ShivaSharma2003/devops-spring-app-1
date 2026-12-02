package example.springbootapp1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/welcome")
public class WelComeController {

    @GetMapping
    public static ResponseEntity<String> welcomeMessage(){
        return ResponseEntity.ok("Application is working");
    }
    @GetMapping("/v2")
    public static ResponseEntity<Map<String, String>> welcomeMessageV2(){
        Map<String, String> response = new HashMap<>();
        response.put("Status" , "Success");
        return ResponseEntity.ok(response);
    }
    @GetMapping("/v3")
    public static ResponseEntity<String> welcomeMessageV3(){
        return ResponseEntity.ok("Success....");
    }
}
