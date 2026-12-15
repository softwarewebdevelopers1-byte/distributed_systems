package com.distributed.systems.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.distributed.systems.models.UserModel;
import com.distributed.systems.projections.UserProjection;

public interface UserRepo extends JpaRepository<UserModel, UUID> {
    Optional<UserProjection> findUserProjectionByEmail(String email);

    boolean existsByEmail(String email);
}
