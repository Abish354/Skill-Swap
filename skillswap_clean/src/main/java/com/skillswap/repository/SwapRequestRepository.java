package com.skillswap.repository;

import com.skillswap.model.SwapRequest;
import com.skillswap.model.SwapStatus;
import com.skillswap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SwapRequestRepository extends JpaRepository<SwapRequest, Long> {
    List<SwapRequest> findBySenderOrReceiverOrderByCreatedAtDesc(User sender, User receiver);
    List<SwapRequest> findByReceiverAndStatus(User receiver, SwapStatus status);

    @Query("SELECT COUNT(r) FROM SwapRequest r WHERE (r.sender = :user OR r.receiver = :user) AND r.status = :status")
    long countByUserAndStatus(@Param("user") User user, @Param("status") SwapStatus status);
}
