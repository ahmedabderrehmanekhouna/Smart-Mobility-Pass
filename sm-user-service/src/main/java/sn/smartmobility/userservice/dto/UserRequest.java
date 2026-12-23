package sn.smartmobility.userservice.dto;

import jakarta.validation.constraints.*;
import sn.smartmobility.userservice.entity.Role;

/** Corps de requête pour la création et la mise à jour (un éventuel "id" envoyé est ignoré). */
public record UserRequest(
        @NotBlank(message = "Le nom est obligatoire") String lastname,
        @NotBlank(message = "Le prénom est obligatoire") String firstname,
        @NotBlank(message = "Le numéro de téléphone est obligatoire")
        @Pattern(regexp = "^\\+?[0-9]{9,15}$", message = "Numéro de téléphone invalide")
        String phonenumber,
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Email invalide") String email,
        @NotBlank(message = "Le mot de passe est obligatoire")
        @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
        String password,
        @NotNull(message = "Le rôle est obligatoire (USER, OPERATOR, ADMIN)") Role role
) {}
