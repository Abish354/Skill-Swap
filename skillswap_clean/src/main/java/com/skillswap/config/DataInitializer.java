package com.skillswap.config;

import com.skillswap.model.*;
import com.skillswap.repository.SkillRepository;
import com.skillswap.repository.SwapRequestRepository;
import com.skillswap.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final SkillRepository skillRepository;
    private final SwapRequestRepository swapRequestRepository;

    public DataInitializer(UserService userService,
                           SkillRepository skillRepository,
                           SwapRequestRepository swapRequestRepository) {
        this.userService = userService;
        this.skillRepository = skillRepository;
        this.swapRequestRepository = swapRequestRepository;
    }

    @Override
    public void run(String... args) {
        User priya = userService.registerUser("Priya Sharma", "priya@example.com", "password123");
        userService.updateProfile(priya, "Full-stack developer passionate about teaching React.", "Mumbai, India");

        User rahul = userService.registerUser("Rahul Kumar", "rahul@example.com", "password123");
        userService.updateProfile(rahul, "Guitar teacher and music enthusiast.", "Pune, India");

        User sneha = userService.registerUser("Sneha Mehta", "sneha@example.com", "password123");
        userService.updateProfile(sneha, "UX Designer with 5 years of experience.", "Bangalore, India");

        User arjun = userService.registerUser("Arjun Patel", "arjun@example.com", "password123");
        userService.updateProfile(arjun, "Photographer and content creator.", "Delhi, India");

        addSkill(priya, "React Development", "Technology", "Modern React with hooks", SkillType.OFFER, "Expert");
        addSkill(priya, "Java Spring Boot",  "Technology", "Backend development",      SkillType.OFFER, "Expert");
        addSkill(priya, "Spanish",           "Languages",  "Conversational Spanish",   SkillType.WANT,  "Beginner");
        addSkill(priya, "Guitar",            "Music",      "Acoustic guitar basics",   SkillType.WANT,  "Beginner");

        addSkill(rahul, "Guitar",            "Music",      "Acoustic and electric",    SkillType.OFFER, "Expert");
        addSkill(rahul, "Music Theory",      "Music",      "Fundamentals",             SkillType.OFFER, "Intermediate");
        addSkill(rahul, "JavaScript",        "Technology", "Web basics",               SkillType.WANT,  "Beginner");
        addSkill(rahul, "React Development", "Technology", "Frontend development",     SkillType.WANT,  "Beginner");

        addSkill(sneha, "UI/UX Design",   "Design",     "Figma, user research",      SkillType.OFFER, "Expert");
        addSkill(sneha, "Graphic Design", "Design",     "Branding, Adobe CC",        SkillType.OFFER, "Expert");
        addSkill(sneha, "Data Science",   "Technology", "Python, ML basics",         SkillType.WANT,  "Beginner");
        addSkill(sneha, "Photography",    "Photography","Portrait photography",       SkillType.WANT,  "Beginner");

        addSkill(arjun, "Photography",    "Photography","DSLR, portrait, landscape", SkillType.OFFER, "Expert");
        addSkill(arjun, "Video Editing",  "Design",     "Premiere Pro",              SkillType.OFFER, "Intermediate");
        addSkill(arjun, "Copywriting",    "Writing",    "Blog and marketing copy",   SkillType.WANT,  "Beginner");
        addSkill(arjun, "UI/UX Design",   "Design",     "Design principles",         SkillType.WANT,  "Beginner");

        SwapRequest swap = new SwapRequest();
        swap.setSender(priya);
        swap.setReceiver(rahul);
        swap.setOfferedSkillName("React Development");
        swap.setWantedSkillName("Guitar");
        swap.setMessage("Hi Rahul! I'd love to teach you React in exchange for guitar lessons!");
        swap.setStatus(SwapStatus.PENDING);
        swapRequestRepository.save(swap);
    }

    private void addSkill(User user, String name, String category,
                          String description, SkillType type, String level) {
        Skill s = new Skill();
        s.setUser(user);
        s.setName(name);
        s.setCategory(category);
        s.setDescription(description);
        s.setType(type);
        s.setLevel(level);
        skillRepository.save(s);
    }
}
