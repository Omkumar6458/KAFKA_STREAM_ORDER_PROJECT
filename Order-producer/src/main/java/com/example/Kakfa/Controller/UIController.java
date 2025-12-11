package com.example.Kakfa.Controller;




import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UIController {

    @GetMapping("/ui")
    public String ui() {
        return "redirect:/index.html";
    }
}
