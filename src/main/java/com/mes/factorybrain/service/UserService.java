package com.mes.factorybrain.service;

import com.mes.factorybrain.entity.User;
import com.mes.factorybrain.exception.ResourceNotFoundException;
import com.mes.factorybrain.modules.user.UserCreateRequest;
import com.mes.factorybrain.repository.DepartmentRepository;
import com.mes.factorybrain.repository.RoleRepository;
import com.mes.factorybrain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @Transactional
    public User createUser(UserCreateRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new RuntimeException("Employee code already exists");
        }

        User user = new User();
        user.setEmployeeCode(request.getEmployeeCode());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setActive(true);

        if (request.getRoleIds() != null) {
            user.setRoles(new HashSet<>(roleRepository.findAllById(request.getRoleIds())));
        }
        if (request.getDepartmentIds() != null) {
            user.setDepartments(new HashSet<>(departmentRepository.findAllById(request.getDepartmentIds())));
        }

        return userRepository.save(user);
    }

    @Transactional
    public User updateUser(Long id, UserCreateRequest request) {
        User user = getUserById(id);

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());

        if (request.getRoleIds() != null) {
            user.setRoles(new HashSet<>(roleRepository.findAllById(request.getRoleIds())));
        }
        if (request.getDepartmentIds() != null) {
            user.setDepartments(new HashSet<>(departmentRepository.findAllById(request.getDepartmentIds())));
        }

        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        user.setActive(false);
        userRepository.save(user);
    }
}
