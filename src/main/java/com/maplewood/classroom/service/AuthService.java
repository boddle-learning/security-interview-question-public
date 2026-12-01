package com.maplewood.classroom.service;

import com.maplewood.classroom.data.User;
import com.maplewood.classroom.data.UserRepository;
import com.maplewood.classroom.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository users;
    private final JwtService jwt;
    private final BCryptPasswordEncoder passwords = new BCryptPasswordEncoder();

    public AuthService(UserRepository users, JwtService jwt) {
        this.users = users;
        this.jwt = jwt;
    }

    /** Returns a token for the user, or fails with 401 when the email or password is wrong. */
    public String login(String email, String password) {
        User user = users.findByEmail(email)
                .filter(found -> passwords.matches(password, found.passwordHash()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        return jwt.issue(user.id(), user.role());
    }
}
