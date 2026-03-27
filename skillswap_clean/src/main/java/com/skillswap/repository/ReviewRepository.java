package com.skillswap.repository;

import com.skillswap.model.Review;
import com.skillswap.model.SwapRequest;
import com.skillswap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByReviewedOrderByCreatedAtDesc(User reviewed);
    boolean existsByReviewerAndSwapRequest(User reviewer, SwapRequest swapRequest);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.reviewed = :user")
    Double findAverageRatingByUser(@Param("user") User user);
}
