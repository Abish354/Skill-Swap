package com.skillswap.service;

import com.skillswap.model.User;
import com.skillswap.repository.UserRepository;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String[] AVATAR_COLORS = {
        "#C85A2E","#5E7C60","#3B6EA5","#8E44AD",
        "#D35400","#1ABC9C","#E74C3C","#2C3E50"
    };

    public UserService(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
        return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .roles("USER")
            .build();
    }

    @Transactional
    public User registerUser(String username, String email, String password) {
        if (userRepository.existsByEmail(email)) throw new IllegalArgumentException("Email already registered");
        if (userRepository.existsByUsername(username)) throw new IllegalArgumentException("Username already taken");
        String color = AVATAR_COLORS[(int)(Math.random() * AVATAR_COLORS.length)];
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setAvatarColor(color);
        user.setRating(0.0);
        user.setTotalSwaps(0);
        user.setReviewCount(0);
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) { return userRepository.findByEmail(email); }
    public Optional<User> findByUsername(String username) { return userRepository.findByUsername(username); }
    public Optional<User> findById(Long id) { return userRepository.findById(id); }
    public List<User> findAllUsers() { return userRepository.findAll(); }
    public List<User> searchUsers(String query) { return userRepository.searchUsers(query); }
    public List<User> findUsersWithOfferedSkills(Long excludeId) { return userRepository.findAllWithOfferedSkills(excludeId); }

    @Transactional
    public User updateProfile(User user, String bio, String location) {
        user.setBio(bio);
        user.setLocation(location);
        return userRepository.save(user);
    }

    @Transactional
    public void updateRating(User user, Double avgRating) {
        if (avgRating != null) {
            user.setRating(Math.round(avgRating * 10.0) / 10.0);
            userRepository.save(user);
        }
    }

    @Transactional
    public void incrementSwapCount(User user) {
        user.setTotalSwaps(user.getTotalSwaps() + 1);
        userRepository.save(user);
    }
}
