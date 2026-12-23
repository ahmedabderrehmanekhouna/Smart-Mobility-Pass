package sn.smartmobility.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.smartmobility.userservice.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
    boolean existsByPhonenumber(String phonenumber);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByPhonenumberAndIdNot(String phonenumber, Long id);
}
