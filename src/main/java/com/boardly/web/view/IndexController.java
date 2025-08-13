package com.boardly.web.view;

import com.boardly.post.infra.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {
    private final PostRepository postRepository;

    public IndexController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", postRepository.findTop10ByOrderByCreatedAtDesc());
        return "index";
    }
}
