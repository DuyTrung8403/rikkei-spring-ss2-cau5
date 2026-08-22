package ra.edu.ss2cau2.repositories;

import org.springframework.stereotype.Repository;
import ra.edu.ss2cau2.models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>(Arrays.asList(
            new User(1, "trungnd", "trungnd@gmail.com", "admin"),
            new User(2, "kiennd", "kiennd@gmail.com", "user"),
            new User(3, "linhnt", "linhnt@gmail.com", "user")
    ));

    public List<User> findAll() {
        return users;
    }

    public User findById(Integer id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
