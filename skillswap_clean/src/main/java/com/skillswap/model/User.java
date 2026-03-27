package com.skillswap.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 500)
    private String bio;

    @Column(length = 100)
    private String location;

    @Column(nullable = false)
    private String avatarColor = "#C85A2E";

    @Column(nullable = false)
    private Double rating = 0.0;

    @Column(nullable = false)
    private Integer totalSwaps = 0;

    @Column(nullable = false)
    private Integer reviewCount = 0;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Skill> skills = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    public User() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getAvatarColor() { return avatarColor; }
    public void setAvatarColor(String avatarColor) { this.avatarColor = avatarColor; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public Integer getTotalSwaps() { return totalSwaps; }
    public void setTotalSwaps(Integer totalSwaps) { this.totalSwaps = totalSwaps; }
    public Integer getReviewCount() { return reviewCount; }
    public void setReviewCount(Integer reviewCount) { this.reviewCount = reviewCount; }
    public List<Skill> getSkills() { return skills; }
    public void setSkills(List<Skill> skills) { this.skills = skills; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getInitials() {
        if (username == null || username.isEmpty()) return "?";
        String[] parts = username.split(" ");
        if (parts.length >= 2) return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        return username.substring(0, Math.min(2, username.length())).toUpperCase();
    }

    public List<Skill> getOfferedSkills() {
        List<Skill> list = new ArrayList<>();
        for (Skill s : skills) { if (s.getType() == SkillType.OFFER) list.add(s); }
        return list;
    }

    public List<Skill> getWantedSkills() {
        List<Skill> list = new ArrayList<>();
        for (Skill s : skills) { if (s.getType() == SkillType.WANT) list.add(s); }
        return list;
    }
}
