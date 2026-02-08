package com.iAcademy.Service;

import com.iAcademy.Document.User;
import com.iAcademy.Repositories.UserRepository;
import com.iAcademy.dtos.UserDto;
import com.iAcademy.exceptions.DuplicateEmailException;
import com.iAcademy.exceptions.ResourceNotFoundException;
import com.iAcademy.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static java.lang.module.ModuleDescriptor.read;


@Service
@RequiredArgsConstructor
public class
UserService {


    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final UserMapper userMapper;


    public UserDto getById(String id) {
        User user = read(id);

        return userMapper.toDto(user);
    }

    private User read(String id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        return user;
    }
    public void validateEmailUnique(String email,String userId) {
        repo.findByEmail(email)
                .ifPresent(user -> {
                    if (userId == null || !user.getId().equals(userId)) {
                        throw new DuplicateEmailException("Email " + email + " already exists");
                    }
                });


    }

    public void deleteUserById(String id) {
        read(id);


        repo.deleteById(id);
    }

    public User createUser(User user) {

        validateEmailUnique(user.getEmail(), null);

        String hashedPassword = encoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        return repo.save(user);

    }




    public User updateUser(String id, User user) {
        User existingUser = read(id);
        if (!existingUser.getEmail().equals(user.getEmail()))
            validateEmailUnique(user.getEmail(), id);

        existingUser.setName(user.getName());
        // Update other fields as necessary
        return repo.save(existingUser);
    }



    public List<UserDto> getAll() {
        return repo.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }


    public User getUserById(String id) {
        return read(id);
    }
    public List<UserDto> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name)
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }



}




