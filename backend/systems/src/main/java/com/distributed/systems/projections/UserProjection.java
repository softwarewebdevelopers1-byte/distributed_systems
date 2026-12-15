package com.distributed.systems.projections;

import java.util.Set;

import com.distributed.systems.enums.UserRoles;

public record UserProjection(String email, String password, Set<UserRoles> userRoles) {

}
