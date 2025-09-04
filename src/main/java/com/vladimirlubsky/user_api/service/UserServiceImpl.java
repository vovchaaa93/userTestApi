package com.vladimirlubsky.user_api.service;

import com.vladimirlubsky.user_api.dto.RoleDto;
import com.vladimirlubsky.user_api.exception.UserNotFoundException;
import com.vladimirlubsky.user_api.dto.UserRequest;
import com.vladimirlubsky.user_api.dto.UserResponse;
import com.vladimirlubsky.user_api.entity.Role;
import com.vladimirlubsky.user_api.entity.User;
import com.vladimirlubsky.user_api.exception.ValidationException;
import com.vladimirlubsky.user_api.repository.RoleRepository;
import com.vladimirlubsky.user_api.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    @Transactional
    public UserResponse createUser(UserRequest userRequest) {

        if (userRepository.existsByPhoneNumber(userRequest.getPhoneNumber())) {
            throw new ValidationException("Номер: " + userRequest.getPhoneNumber() + " уже существует");
        }

        Role role = roleRepository.findByRoleName(userRequest.getRoleName())
                .orElseGet(() -> createNewRole(userRequest.getRoleName()));

        User user = new User();
        user.setFio(userRequest.getFio());
        user.setPhoneNumber(userRequest.getPhoneNumber());
        user.setAvatar(userRequest.getAvatar());
        user.setRole(role);

        userRepository.save(user);

        log.info("Создан пользователь с id: {}", user.getId());

        return userToResponse(user);
    }

    @Override
    @Cacheable(value = "users", key = "#userId")
    public UserResponse getUserById(UUID userId) {
        User user = userRepository.findById(userId)
                        .orElseThrow(() -> new UserNotFoundException("Пользователь с id: " + userId + " не найден"));

        log.info("Получен пользователь с id: {}", userId);

        return userToResponse(user);
    }

    @Override
    @Transactional
    @CachePut(value = "users", key = "#userId")
    public UserResponse updateUser(UUID userId, UserRequest userRequest) {

        if (userRepository.existsByPhoneNumber(userRequest.getPhoneNumber())) {
            throw new ValidationException("Номер: " + userRequest.getPhoneNumber() + " уже существует");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с id: " + userId + " не найден"));

        Role role = roleRepository.findByRoleName(userRequest.getRoleName())
                .orElseGet(() -> createNewRole(userRequest.getRoleName()));

        user.setFio(userRequest.getFio());
        user.setPhoneNumber(userRequest.getPhoneNumber());
        user.setAvatar(userRequest.getAvatar());
        user.setRole(role);

        userRepository.save(user);
        log.info("Пользователь с id{} обновлен", userId);

        return userToResponse(user);
    }

    @Override
    @Transactional
    @CacheEvict (value = "users", key = "#userId")
    public void deleteUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с id: " + userId + " не найден"));

        userRepository.delete(user);
        log.info("Пользователь с id{} удален:", userId);
    }

    private Role createNewRole(String roleName) {
        Role newRole = new Role();
        newRole.setRoleName(roleName);
        return roleRepository.save(newRole);
    }

    private UserResponse userToResponse(User user) {

        RoleDto roleDto = new RoleDto(user.getRole().getId(), user.getRole().getRoleName());

        return new UserResponse(user.getId(),
                user.getFio(),
                user.getPhoneNumber(),
                user.getAvatar(),
                roleDto);
    }
}
