package sn.smartmobility.userservice.mapper;

import org.springframework.stereotype.Component;
import sn.smartmobility.userservice.dto.UserRequest;
import sn.smartmobility.userservice.dto.UserResponse;
import sn.smartmobility.userservice.entity.UserEntity;

@Component
public class UserMapper {

    /** Copie les champs du DTO vers l'entité (hors mot de passe, géré par le service). */
    public void updateEntity(UserEntity entity, UserRequest request) {
        entity.setLastname(request.lastname());
        entity.setFirstname(request.firstname());
        entity.setPhonenumber(request.phonenumber());
        entity.setEmail(request.email().toLowerCase());
        entity.setRole(request.role());
    }

    public UserResponse toResponse(UserEntity e) {
        return new UserResponse(e.getId(), e.getLastname(), e.getFirstname(),
                e.getPhonenumber(), e.getEmail(), e.getRole());
    }
}
