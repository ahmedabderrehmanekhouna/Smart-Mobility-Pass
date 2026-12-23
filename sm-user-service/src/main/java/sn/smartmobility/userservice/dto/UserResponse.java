package sn.smartmobility.userservice.dto;

import sn.smartmobility.userservice.entity.Role;

/** Représentation renvoyée au client : le mot de passe n'est jamais exposé. */
public record UserResponse(
        Long id, String lastname, String firstname,
        String phonenumber, String email, Role role
) {}
