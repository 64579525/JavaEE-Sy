package cn.edu.zust.se.dao;

import cn.edu.zust.se.model.Concern;
import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface UserMapper {

    int insertUser(User user);

    int updateUser(User user);

    int deletePicturesByUserId(@Param("userId") int userId);

    int deleteConcernsByUserId(@Param("userId") int userId);

    int deleteUserById(@Param("userId") int userId);

    List<User> selectAllUsers();

    User selectUserById(@Param("userId") int userId);

    int insertPicture(Picture picture);

    List<Picture> selectUserPictures(@Param("userId") int userId,
                                     @Param("offset") int offset,
                                     @Param("pageSize") int pageSize);

    List<Picture> selectUserPicturesByTime(@Param("userId") int userId,
                                           @Param("start") Date start,
                                           @Param("end") Date end,
                                           @Param("offset") int offset,
                                           @Param("pageSize") int pageSize);

    int insertConcern(Concern concern);

    int deleteConcern(Concern concern);

    List<User> selectFollows(@Param("userId") int userId);

    List<User> selectFans(@Param("userId") int userId);

    List<Picture> selectFollowPictures(@Param("userId") int userId,
                                       @Param("offset") int offset,
                                       @Param("pageSize") int pageSize);

    List<Picture> selectFollowPicturesByTime(@Param("userId") int userId,
                                             @Param("start") Date start,
                                             @Param("end") Date end,
                                             @Param("offset") int offset,
                                             @Param("pageSize") int pageSize);

    List<User> selectBigV();

    List<User> findUsersByName(@Param("name") String name);

    List<Picture> findPictureByName(@Param("name") String name);

    List<Picture> findPictureByTag(@Param("tag") String tag);

    List<Picture> selectRecentPictures(@Param("offset") int offset, @Param("pageSize") int pageSize);
}
