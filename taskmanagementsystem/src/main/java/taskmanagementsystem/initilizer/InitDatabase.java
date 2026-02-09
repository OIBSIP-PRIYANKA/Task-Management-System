package taskmanagementsystem.initilizer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import taskmanagementsystem.model.User;
import taskmanagementsystem.repository.UserRepository;

import java.util.List;

@Component
public class InitDatabase implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ✅ MANUAL constructor (replaces @RequiredArgsConstructor)
    public InitDatabase(UserRepository userRepository,
                        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // Prevent duplicate inserts on restart
        if (userRepository.count() > 0) {
            return;
        }

        List<User> users = List.of(
            new User(
                "admin",
                "admin@gmail.com",
                passwordEncoder.encode("admin"),
                "ROLE_ADMIN"
            ),
            new User(
                "user",
                "user@gmail.com",
                passwordEncoder.encode("user"),
                "ROLE_USER"
            )
            
        );

        userRepository.saveAll(users);
        System.out.println("Database initialized with default users");
    }
}
