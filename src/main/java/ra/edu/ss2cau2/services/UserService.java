package ra.edu.ss2cau2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.ss2cau2.models.User;
import ra.edu.ss2cau2.repositories.UserRepository;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllTasks(){
        return userRepository.findAll();
    }
}
