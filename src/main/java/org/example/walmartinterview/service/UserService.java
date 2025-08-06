package org.example.walmartinterview.service;



import org.example.walmartinterview.entity.User;
import org.example.walmartinterview.repo.db1.UserRepoDB1;
import org.example.walmartinterview.repo.db2.UserRepoDB2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepoDB1 userRepoDb1;
    private final UserRepoDB2 userRepoDb2;

    public UserService(UserRepoDB1 userRepoDb1, UserRepoDB2 userRepoDb2) {
        this.userRepoDb1 = userRepoDb1;
        this.userRepoDb2 = userRepoDb2;
    }

    public List<User> getAllFromDb1() {
        return userRepoDb1.findAll();
    }

    public List<User> getAllFromDb2() {
        return userRepoDb2.findAll();
    }

    public void saveToDb1(User user) {
        userRepoDb1.save(user);
    }

    public void saveToDb2(User user) {
        userRepoDb2.save(user);
    }
}

