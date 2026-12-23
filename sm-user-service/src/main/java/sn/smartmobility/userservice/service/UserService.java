package sn.smartmobility.userservice.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.smartmobility.userservice.dto.UserRequest;
import sn.smartmobility.userservice.dto.UserResponse;
import sn.smartmobility.userservice.entity.UserEntity;
import sn.smartmobility.userservice.exceptions.DuplicateUserException;
import sn.smartmobility.userservice.exceptions.UserNotFoundException;
import sn.smartmobility.userservice.mapper.UserMapper;
import sn.smartmobility.userservice.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, UserMapper mapper, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse create(UserRequest request) {
        if (repository.existsByEmail(request.email().toLowerCase())) {
            throw new DuplicateUserException("Un compte existe déjà avec cet email");
        }
        if (repository.existsByPhonenumber(request.phonenumber())) {
            throw new DuplicateUserException("Un compte existe déjà avec ce numéro de téléphone");
        }
        UserEntity user = new UserEntity();
        mapper.updateEntity(user, request);
        user.setPassword(passwordEncoder.encode(request.password()));
        return mapper.toResponse(repository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public UserResponse update(Long id, UserRequest request) {
        UserEntity user = getOrThrow(id);
        if (repository.existsByEmailAndIdNot(request.email().toLowerCase(), id)) {
            throw new DuplicateUserException("Cet email est déjà utilisé par un autre compte");
        }
        if (repository.existsByPhonenumberAndIdNot(request.phonenumber(), id)) {
            throw new DuplicateUserException("Ce numéro est déjà utilisé par un autre compte");
        }
        mapper.updateEntity(user, request);
        user.setPassword(passwordEncoder.encode(request.password()));
        return mapper.toResponse(repository.save(user));
    }

    private UserEntity getOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }
}
