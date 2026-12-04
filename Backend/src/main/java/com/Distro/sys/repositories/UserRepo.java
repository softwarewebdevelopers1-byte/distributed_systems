package com.Distro.sys.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Distro.sys.models.UserModel;
import com.Distro.sys.projections.JwtPayloadProjection;
import com.Distro.sys.projections.LoginProjection;

public interface UserRepo extends JpaRepository<UserModel, UUID> {

    @Query("""
            SELECT new com.Distro.sys.projections.JwtPayloadProjection(u.username)
            FROM UserModel u
            WHERE u.username = :userName
            """)
    Optional<JwtPayloadProjection> findByUserName(@Param("userName") String userName);

    Optional<LoginProjection> findByEmail(String email);

    boolean existsByEmail(String email);
}
