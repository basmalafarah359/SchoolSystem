package com.iAcademy.contollers;

import com.iAcademy.Document.User;
import com.iAcademy.Service.UserService;
import com.iAcademy.dtos.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserContoller {
    private UserService service;

    public UserContoller(UserService service) {
        this.service = service;
    }


    @GetMapping("/{id}")
    @Operation(description = "getting user by id")
    public User getUserById(@PathVariable String id) {
        return service.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable String id) {
        service.deleteUserById(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.createUser(user);

    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User user) {
        return service.updateUser(id, user);
    }
    @GetMapping("/search")
    public List<UserDto> searchByName(@RequestParam String name) {

        return service.searchByName(name);
    }

}
