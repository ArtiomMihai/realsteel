package org.example.realsteel.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.realsteel.entity.User;
import org.example.realsteel.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(User user) {
        user.setId(null);
        return userRepository.save(user);
    }
}
