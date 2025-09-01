package service;

import dao.UserDao;
import dao.implement.UserDaoImpl;
import models.User;

public class UserServiceImpl implements UserService{
    UserDao userDao = new UserDaoImpl();
    @Override
    public User login(String username, String password) {
        User user = this.get(username);
        if (user != null && password.equals(user.getPassWord())) {
            return user;
        }
        return null;
    }
    @Override
    public User get(String username) {
        return userDao.get(username);
    }
    @Override
    public boolean updatePassword(String email, String newPassword) {
        return userDao.updatePasswordByEmail(email, newPassword);
    }

}
