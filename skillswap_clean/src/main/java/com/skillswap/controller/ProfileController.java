package com.skillswap.controller;

import com.skillswap.model.*;
import com.skillswap.service.SkillService;
import com.skillswap.service.SwapService;
import com.skillswap.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProfileController {

    private final UserService userService;
    private final SkillService skillService;
    private final SwapService swapService;

    public ProfileController(UserService userService, SkillService skillService, SwapService swapService) {
        this.userService = userService;
        this.skillService = skillService;
        this.swapService = swapService;
    }

    private User getCurrentUser(Authentication auth) {
        return userService.findByEmail(auth.getName()).orElseThrow();
    }

    @GetMapping("/profile")
    public String myProfile(Authentication auth, Model model) {
        User user = getCurrentUser(auth);
        model.addAttribute("currentUser", user);
        model.addAttribute("profileUser", user);
        model.addAttribute("reviews", swapService.getUserReviews(user));
        model.addAttribute("categories", skillService.getCategories());
        model.addAttribute("isOwnProfile", true);
        return "profile";
    }

    @GetMapping("/profile/{username}")
    public String viewProfile(@PathVariable String username, Authentication auth, Model model) {
        User currentUser = getCurrentUser(auth);
        User profileUser = userService.findByUsername(username).orElse(null);
        if (profileUser == null) return "redirect:/browse";
        if (profileUser.getId().equals(currentUser.getId())) return "redirect:/profile";
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("profileUser", profileUser);
        model.addAttribute("reviews", swapService.getUserReviews(profileUser));
        model.addAttribute("isOwnProfile", false);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String bio, @RequestParam String location,
                                Authentication auth, RedirectAttributes ra) {
        User user = getCurrentUser(auth);
        userService.updateProfile(user, bio, location);
        ra.addFlashAttribute("success", "Profile updated successfully!");
        return "redirect:/profile";
    }

    @PostMapping("/profile/skills/add")
    public String addSkill(@RequestParam String name,
                           @RequestParam String category,
                           @RequestParam(required = false) String description,
                           @RequestParam String type,
                           @RequestParam(defaultValue = "Beginner") String level,
                           Authentication auth, RedirectAttributes ra) {
        User user = getCurrentUser(auth);
        try {
            SkillType skillType = SkillType.valueOf(type.toUpperCase());
            skillService.addSkill(user, name.trim(), category, description, skillType, level);
            ra.addFlashAttribute("success", "Skill added!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed: " + e.getMessage());
        }
        return "redirect:/profile";
    }

    @PostMapping("/profile/skills/{id}/delete")
    public String deleteSkill(@PathVariable Long id, Authentication auth, RedirectAttributes ra) {
        skillService.deleteSkill(id, getCurrentUser(auth));
        ra.addFlashAttribute("success", "Skill removed.");
        return "redirect:/profile";
    }
}
