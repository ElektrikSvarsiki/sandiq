package com.sandiq.user;

import com.sandiq.user.dto.UserRegistrationRequest;
import com.sandiq.user.dto.UserUpdateRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("api/v1/customers")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public void registerCustomer(@RequestBody @Valid UserRegistrationRequest userRegistrationRequest){
        log.info("new user registration {}", userRegistrationRequest);
        userService.registerCustomer(userRegistrationRequest);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getCustomer(@PathVariable("id") Integer id) {
        User user = userService.getCustomer(id);

        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateCustomer(
            @PathVariable("id") Integer id,
            @Valid @RequestBody UserUpdateRequest request) {
        User updated = userService.updateCustomer(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") int id){
        userService.deleteCustomer(id);
        return ResponseEntity.noContent().build();

    }

}

