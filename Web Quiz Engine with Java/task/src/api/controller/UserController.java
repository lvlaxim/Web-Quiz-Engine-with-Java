package api.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserDetailsManager userDetailsManager;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserDetailsManager userDetailsManager, PasswordEncoder passwordEncoder) {
        this.userDetailsManager = userDetailsManager;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/api/register")
    public ResponseEntity<Void> addUser(@RequestBody @Valid UserCreatingDto user) {
        if (userDetailsManager.userExists(user.email)) {
            return ResponseEntity.badRequest().build();
        }
        userDetailsManager.createUser(
                User.withUsername(user.email)
                        .passwordEncoder(passwordEncoder::encode)
                        .password(user.password)
                        .roles("USER")
                        .build()
        );
        return ResponseEntity.ok().build();
    }

    public record UserCreatingDto(

            @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
            String email,

            @Size(min = 5) String password) {
    }

}
