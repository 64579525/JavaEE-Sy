package cn.edu.zust.se.dao;

import cn.edu.zust.se.model.User;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserAnnotationMapper {

    @Select("SELECT * FROM user ORDER BY id")
    @Results(id = "annotationUserResultMap", value = {
            @Result(column = "regist_time", property = "registTime")
    })
    List<User> selectAllUsers();

    @Select("SELECT * FROM user WHERE username LIKE CONCAT('%', #{name}, '%')")
    @Results(id = "annotationFindUserResultMap", value = {
            @Result(column = "regist_time", property = "registTime")
    })
    List<User> findUsersByName(String name);
}
