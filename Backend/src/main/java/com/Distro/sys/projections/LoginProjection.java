package com.Distro.sys.projections;

public record LoginProjection(
        String email,
        String passwordHash) {

}
