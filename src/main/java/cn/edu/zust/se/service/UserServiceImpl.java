package cn.edu.zust.se.service;

import cn.edu.zust.se.dao.UserMapper;
import cn.edu.zust.se.model.Concern;
import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public int addUser(User user) {
        return userMapper.insertUser(user);
    }

    public int updateUser(User user) {
        return userMapper.updateUser(user);
    }

    public int deleteUser(int userId) {
        userMapper.deleteConcernsByUserId(userId);
        userMapper.deletePicturesByUserId(userId);
        return userMapper.deleteUserById(userId);
    }

    public List<User> listUsers() {
        return userMapper.selectAllUsers();
    }

    public User getUserById(int userId) {
        return userMapper.selectUserById(userId);
    }

    public int addPicture(Picture picture) {
        return userMapper.insertPicture(picture);
    }

    public int followUser(Concern concern) {
        return userMapper.insertConcern(concern);
    }

    public int unfollowUser(Concern concern) {
        return userMapper.deleteConcern(concern);
    }

    @Override
    public List<User> getBigV() {
        return userMapper.selectBigV();
    }

    public List<User> getFans(int userId) {
        return userMapper.selectFans(userId);
    }

    @Override
    public List<User> getFollows(int userId) {
        return userMapper.selectFollows(userId);
    }

    @Override
    public List<Picture> getUserPictures(int userId, int pageNo, int pageSize) {
        return userMapper.selectUserPictures(userId, toOffset(pageNo, pageSize), pageSize);
    }

    @Override
    public List<Picture> getUserPictures(int userId, Date startTime, Date endTime, int pageNo, int pageSize) {
        return userMapper.selectUserPicturesByTime(
                userId,
                startTime,
                endTime,
                toOffset(pageNo, pageSize),
                pageSize
        );
    }

    @Override
    public List<Picture> getFollowPictures(int userId, int pageNo, int pageSize) {
        return userMapper.selectFollowPictures(userId, toOffset(pageNo, pageSize), pageSize);
    }

    @Override
    public List<Picture> getFollowPictures(int userId, Date startTime, Date endTime, int pageNo, int pageSize) {
        return userMapper.selectFollowPicturesByTime(
                userId,
                startTime,
                endTime,
                toOffset(pageNo, pageSize),
                pageSize
        );
    }

    @Override
    public List<Picture> getRecentPictures(int pageNo, int pageSize) {
        return userMapper.selectRecentPictures(toOffset(pageNo, pageSize), pageSize);
    }

    @Override
    public List<User> findUsersByName(String username) {
        return userMapper.findUsersByName(username);
    }

    @Override
    public List<Picture> findPictureByName(String pictureName) {
        return userMapper.findPictureByName(pictureName);
    }

    @Override
    public List<Picture> findPictureByTag(String tagName) {
        return userMapper.findPictureByTag(tagName);
    }

    private int toOffset(int pageNo, int pageSize) {
        if (pageNo < 1 || pageSize < 1) {
            throw new IllegalArgumentException("pageNo and pageSize must be greater than 0");
        }
        return (pageNo - 1) * pageSize;
    }
}
