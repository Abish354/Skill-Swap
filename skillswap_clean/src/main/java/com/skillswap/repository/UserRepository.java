package com.skillswap.repository;

import com.skillswap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    @Query("SELECT DISTINCT u FROM User u JOIN u.skills s " +
           "WHERE LOWER(s.name) LIKE LOWER(CONCAT('%',:q,'%')) " +
           "OR LOWER(s.category) LIKE LOWER(CONCAT('%',:q,'%')) " +
           "OR LOWER(u.username) LIKE LOWER(CONCAT('%',:q,'%')) " +
           "OR LOWER(u.location) LIKE LOWER(CONCAT('%',:q,'%'))")
    List<User> searchUsers(@Param("q") String q);

    @Query("SELECT DISTINCT u FROM User u JOIN u.skills s WHERE s.type = 'OFFER' AND u.id != :excludeId")
    List<User> findAllWithOfferedSkills(@Param("excludeId") Long excludeId);
}
