package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.Comment;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.Post;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.CommentRepository;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.PostRepository;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Controller
@RequestMapping("/posts")
public class PostsController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listPosts(Model model) {
        List<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        model.addAttribute("post", new Post());
        return "posts";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("post", new Post());
        return "posts"; // Update this to the correct view name
    }

    @PostMapping
    public String savePost(@ModelAttribute("post") Post post, HttpSession session) {
        String username = (String) session.getAttribute("username");
        User author = userRepository.findByUsername(username).orElseThrow(); // Ensure you have a method to find by username

        post.setAuthor(author);
        post.setCreatedAt(LocalDateTime.now());
        postRepository.save(post);
        return "redirect:/posts";
    }

    @PostMapping("/{postId}/comments")
    public String addComment(@PathVariable Long postId,
                             @RequestParam String content,
                             HttpSession session) {
        Post post = postRepository.findById(postId).orElseThrow();
        String username = (String) session.getAttribute("username");
        User user = userRepository.findByUsername(username).orElseThrow(); // Ensure you have a method to find by username

        Comment comment = new Comment();
        comment.setPost(post);
        comment.setAuthor(user);
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());

        commentRepository.save(comment);
        return "redirect:/posts";
    }
}