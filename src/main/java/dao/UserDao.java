package dao;

import models.User;

public interface UserDao {
    User get(String username);
    boolean updatePasswordByEmail(String email, String newPassword);

}
