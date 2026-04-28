package cn.edu.zust.se.service;

import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;

import java.util.Date;
import java.util.List;

public interface UserService {
    //1.大V排行榜，粉丝最多的10个人
    List<User> getBigV();

    //2.分页获取指定用户的照片
    List<Picture> getUserPictures(int userId, int pageNo, int pageSize);

    //3.分页获取指定用户特定时间段内发布的照片，如果startTime为空，则表示开始时间不限，endTime为空则表示截止到当前时间
    List<Picture> getUserPictures(int userId, Date startTime, Date endTime, int pageNo, int pageSize);

    //4.获取指定用户关注的用户
    List<User> getFollows(int userId);

    //5.分页获取指定用户关注的用户的照片
    List<Picture> getFollowPictures(int userId, int pageNo, int pageSize);

    //6.分页获取指定用户关注的用户的特定时间段内发布的照片
    List<Picture> getFollowPictures(int userId, Date startTime, Date endTime, int pageNo, int pageSize);

    //7.分页获取系统中最新上传的照片
    List<Picture> getRecentPictures(int pageNo, int pageSize);

    //8.根据用户名模糊查询用户
    List<User> findUsersByName(String username);

    //9.根据图片名模糊查询图片
    List<Picture> findPictureByName(String pictureName);

    //10.根据标签模糊查询图片
    List<Picture> findPictureByTag(String tagName);
}
