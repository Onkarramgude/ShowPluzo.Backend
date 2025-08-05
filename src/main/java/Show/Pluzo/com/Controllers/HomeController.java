package Show.Pluzo.com.Controllers;

import Show.Pluzo.com.Entity.User;
import Show.Pluzo.com.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth") // Changed from /user to /auth to avoid conflict
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class HomeController {

	@Autowired
    private UserService userService;

    @GetMapping
    public String homePage() {
        return "Welcome to Show.Pluzo.com";
    }

    // ✅ Register User with email-password (form login)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.userExists(user.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already exists!"));
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        userService.saveUser(user);
        return ResponseEntity.ok(Map.of("message", "User registered successfully!"));
    }

    // ✅ Login User (email-password)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        User user = userService.login(email, password);

        if (user != null) {
            return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "user", Map.of(
                    "id", user.getId(),
                    "username", user.getUsername(),
                    "email", user.getEmail(),
                    "role", user.getRole()
                )
            ));
        }

        return ResponseEntity.status(401).body(Map.of("message", "Invalid email or password"));
    }

    // ✅ Delete user by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (userService.deleteUserById(id)) {
            return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
        } else {
            return ResponseEntity.status(404).body(Map.of("message", "User not found"));
        }
    }
}