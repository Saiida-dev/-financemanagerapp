package com.university.finance.pattern.factory;
import com.university.finance.model.User;
public class UserFactory {
    public static User create(String username, String password) {
        return new User(username, password);
    }
}

