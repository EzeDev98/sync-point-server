package com.sp.syncPoint.feature.user.repository;

import com.sp.syncPoint.feature.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Repository for users. */
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPhoneNumberOrEmailOrUsername(String phoneNumber, String email, String username);
    Optional<User> findByPhoneNumber(String phoneNumber);
    boolean existsByUserRefId(String refId);;
    Optional<User> findByInternalAuthId(String keycloakId);
    Optional<User> findByUsername(String username);
}
