package com.skillswap.controller;

import com.skillswap.model.User;
import com.skillswap.service.SkillService;
import com.skillswap.service.SwapService;
import com.skillswap.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class HomeController {

    private final UserService userService;
    private final SkillService skillService;
    private final SwapService swapService;

    public HomeController(UserService userService, SkillService skillService, SwapService swapService) {
        this.userService = userService;
        this.skillService = skillService;
        this.swapService = swapService;
    }

    @GetMapping("/")
    public String index() { return "index"; }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User user = userService.findByEmail(auth.getName()).orElseThrow();
        List<User> matches = userService.findUsersWithOfferedSkills(user.getId());
        model.addAttribute("currentUser", user);
        model.addAttribute("matches", matches);
        model.addAttribute("recentSwaps", swapService.getUserSwaps(user));
        model.addAttribute("pendingCount", swapService.countPendingSwaps(user));
        return "dashboard";
    }

    @GetMapping("/browse")
    public String browse(@RequestParam(required = false) String query,
                         @RequestParam(required = false) String category,
                         Authentication auth, Model model) {
        User currentUser = auth != null ? userService.findByEmail(auth.getName()).orElse(null) : null;
        List<User> users;
        if (query != null && !query.trim().isEmpty()) {
            users = userService.searchUsers(query.trim());
        } else {
            users = userService.findAllUsers();
        }
        if (currentUser != null) users.removeIf(u -> u.getId().equals(currentUser.getId()));
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("users", users);
        model.addAttribute("query", query);
        model.addAttribute("categories", skillService.getCategories());
        return "browse";
    }
}
