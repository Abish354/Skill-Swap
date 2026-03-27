package com.skillswap.service;

import com.skillswap.model.*;
import com.skillswap.repository.ReviewRepository;
import com.skillswap.repository.SwapRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class SwapService {

    private final SwapRequestRepository swapRequestRepository;
    private final ReviewRepository reviewRepository;
    private final UserService userService;

    public SwapService(SwapRequestRepository swapRequestRepository,
                       ReviewRepository reviewRepository,
                       UserService userService) {
        this.swapRequestRepository = swapRequestRepository;
        this.reviewRepository = reviewRepository;
        this.userService = userService;
    }

    @Transactional
    public SwapRequest sendSwapRequest(User sender, User receiver,
                                       String offeredSkillName, String wantedSkillName,
                                       String message) {
        SwapRequest r = new SwapRequest();
        r.setSender(sender);
        r.setReceiver(receiver);
        r.setOfferedSkillName(offeredSkillName);
        r.setWantedSkillName(wantedSkillName);
        r.setMessage(message);
        r.setStatus(SwapStatus.PENDING);
        return swapRequestRepository.save(r);
    }

    @Transactional
    public Optional<SwapRequest> acceptSwapRequest(Long id, User currentUser) {
        Optional<SwapRequest> opt = swapRequestRepository.findById(id);
        opt.ifPresent(r -> {
            if (r.getReceiver().getId().equals(currentUser.getId()) && r.isPending()) {
                r.setStatus(SwapStatus.ACCEPTED);
                swapRequestRepository.save(r);
            }
        });
        return opt;
    }

    @Transactional
    public Optional<SwapRequest> rejectSwapRequest(Long id, User currentUser) {
        Optional<SwapRequest> opt = swapRequestRepository.findById(id);
        opt.ifPresent(r -> {
            if (r.getReceiver().getId().equals(currentUser.getId()) && r.isPending()) {
                r.setStatus(SwapStatus.REJECTED);
                swapRequestRepository.save(r);
            }
        });
        return opt;
    }

    @Transactional
    public Optional<SwapRequest> completeSwapRequest(Long id, User currentUser) {
        Optional<SwapRequest> opt = swapRequestRepository.findById(id);
        opt.ifPresent(r -> {
            boolean ok = r.getSender().getId().equals(currentUser.getId())
                      || r.getReceiver().getId().equals(currentUser.getId());
            if (ok && r.isAccepted()) {
                r.setStatus(SwapStatus.COMPLETED);
                swapRequestRepository.save(r);
                userService.incrementSwapCount(r.getSender());
                userService.incrementSwapCount(r.getReceiver());
            }
        });
        return opt;
    }

    @Transactional
    public Review leaveReview(SwapRequest swapRequest, User reviewer,
                              User reviewed, Integer rating, String comment) {
        if (reviewRepository.existsByReviewerAndSwapRequest(reviewer, swapRequest))
            throw new IllegalStateException("Already reviewed this swap");
        Review review = new Review();
        review.setReviewer(reviewer);
        review.setReviewed(reviewed);
        review.setSwapRequest(swapRequest);
        review.setRating(rating);
        review.setComment(comment);
        reviewRepository.save(review);
        Double avg = reviewRepository.findAverageRatingByUser(reviewed);
        userService.updateRating(reviewed, avg);
        reviewed.setReviewCount(reviewed.getReviewCount() + 1);
        userService.updateProfile(reviewed, reviewed.getBio(), reviewed.getLocation());
        return review;
    }

    public List<SwapRequest> getUserSwaps(User user) {
        return swapRequestRepository.findBySenderOrReceiverOrderByCreatedAtDesc(user, user);
    }

    public Optional<SwapRequest> findById(Long id) {
        return swapRequestRepository.findById(id);
    }

    public List<Review> getUserReviews(User user) {
        return reviewRepository.findByReviewedOrderByCreatedAtDesc(user);
    }

    public long countPendingSwaps(User user) {
        return swapRequestRepository.countByUserAndStatus(user, SwapStatus.PENDING);
    }

    public boolean hasAlreadyReviewed(User reviewer, SwapRequest swapRequest) {
        return reviewRepository.existsByReviewerAndSwapRequest(reviewer, swapRequest);
    }
}
