package com.movie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
public class MovieController {
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("movies", List.of("Pushpa 2", "Devara", "Kalki 2898 AD", "Game Changer"));
        return "index";
    }
    @PostMapping("/book")
    public String book(@RequestParam String name,
                       @RequestParam String movie,
                       @RequestParam int tickets,
                       Model model) {
        model.addAttribute("name", name);
        model.addAttribute("movie", movie);
        model.addAttribute("tickets", tickets);
        model.addAttribute("total", tickets * 200);
        return "success";
    }
}
