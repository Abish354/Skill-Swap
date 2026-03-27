package com.skillswap.controller;

import com.skillswap.model.*;
import com.skillswap.service.SwapService;
import com.skillswap.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

@Controller
public class SwapController {

    private final SwapService swapService;
    private final UserService userService;

    public SwapController(SwapService swapService, UserService userService) {
        this.swapService = swapService;
        this.userService = userService;
    }

    private User getCurrentUser(Authentication auth) {
        return userService.findByEmail(auth.getName()).orElseThrow();
    }

    @GetMapping("/swaps")
    public String swapsPage(Authentication auth, Model model) {
        User user = getCurrentUser(auth);
        model.addAttribute("currentUser", user);
        model.addAttribute("swaps", swapService.getUserSwaps(user));
        model.addAttribute("pendingCount", swapService.countPendingSwaps(user));
        return "swaps";
    }

    @PostMapping("/swaps/send")
    public String sendSwap(@RequestParam Long receiverId,
                           @RequestParam String offeredSkillName,
                           @RequestParam String wantedSkillName,
                           @RequestParam(required = false) String message,
                           Authentication auth, RedirectAttributes ra) {
        User sender = getCurrentUser(auth);
        User receiver = userService.findById(receiverId).orElse(null);
        if (receiver == null) { ra.addFlashAttribute("error", "User not found."); return "redirect:/browse"; }
        swapService.sendSwapRequest(sender, receiver, offeredSkillName, wantedSkillName, message);
        ra.addFlashAttribute("success", "Swap request sent to " + receiver.getUsername() + "!");
        return "redirect:/swaps";
    }

    @PostMapping("/swaps/{id}/accept")
    public String acceptSwap(@PathVariable Long id, Authentication auth, RedirectAttributes ra) {
        swapService.acceptSwapRequest(id, getCurrentUser(auth));
        ra.addFlashAttribute("success", "Swap accepted!");
        return "redirect:/swaps";
    }

    @PostMapping("/swaps/{id}/reject")
    public String rejectSwap(@PathVariable Long id, Authentication auth, RedirectAttributes ra) {
        swapService.rejectSwapRequest(id, getCurrentUser(auth));
        ra.addFlashAttribute("success", "Swap declined.");
        return "redirect:/swaps";
    }

    @PostMapping("/swaps/{id}/complete")
    public String completeSwap(@PathVariable Long id, Authentication auth, RedirectAttributes ra) {
        swapService.completeSwapRequest(id, getCurrentUser(auth));
        ra.addFlashAttribute("success", "Swap marked as complete!");
        return "redirect:/swaps";
    }

    @PostMapping("/swaps/{id}/review")
    public String leaveReview(@PathVariable Long id,
                              @RequestParam Integer rating,
                              @RequestParam(required = false) String comment,
                              Authentication auth, RedirectAttributes ra) {
        User reviewer = getCurrentUser(auth);
        Optional<SwapRequest> opt = swapService.findById(id);
        if (opt.isEmpty()) { ra.addFlashAttribute("error", "Swap not found."); return "redirect:/swaps"; }
        SwapRequest swap = opt.get();
        User reviewed = swap.getSender().getId().equals(reviewer.getId()) ? swap.getReceiver() : swap.getSender();
        try {
            swapService.leaveReview(swap, reviewer, reviewed, rating, comment);
            ra.addFlashAttribute("success", "Review submitted!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/swaps";
    }
}
