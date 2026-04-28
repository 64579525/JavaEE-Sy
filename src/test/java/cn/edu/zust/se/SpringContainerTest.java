package cn.edu.zust.se;

import cn.edu.zust.se.dao.UserAnnotationMapper;
import cn.edu.zust.se.dao.UserMapper;
import cn.edu.zust.se.model.Concern;
import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;
import cn.edu.zust.se.service.UserServiceImpl;
import com.alibaba.druid.pool.DruidDataSource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.transaction.TestTransaction;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Date;
import java.util.List;

@SpringJUnitConfig
@ContextConfiguration(locations = "classpath:spring-context.xml")
class SpringContainerTest {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserAnnotationMapper userAnnotationMapper;

    @Autowired
    private UserServiceImpl userService;

    @Test
    void springContainerLoadsBeans() throws Exception {
        Assertions.assertNotNull(dataSource);
        Assertions.assertTrue(dataSource instanceof DruidDataSource);
        Assertions.assertNotNull(userMapper);
        Assertions.assertNotNull(userAnnotationMapper);
        Assertions.assertNotNull(userService);

        try (Connection connection = dataSource.getConnection()) {
            Assertions.assertFalse(connection.isClosed());
        }
    }

    @Test
    @Transactional
    void mapperAndServiceCrudFlowWorksInSpringContainer() {
        User user = new User();
        user.setUsername("spring_user_" + System.currentTimeMillis());
        user.setPassword("123456");
        user.setName("Spring Test User");
        user.setIntro("created in spring container test");
        user.setGender(1);
        user.setProvince("Zhejiang");
        user.setCity("Hangzhou");
        user.setRegistTime(new Date());
        user.setType(0);
        user.setEmail("spring@test.com");
        user.setMobile("13800000001");
        user.setQq("10001");
        user.setStatus(1);

        userService.addUser(user);
        Assertions.assertNotNull(user.getId());

        User loaded = userService.getUserById(user.getId());
        Assertions.assertNotNull(loaded);
        Assertions.assertEquals(user.getUsername(), loaded.getUsername());

        loaded.setCity("Ningbo");
        userService.updateUser(loaded);
        Assertions.assertEquals("Ningbo", userService.getUserById(user.getId()).getCity());

        Picture picture = new Picture();
        picture.setName("spring-picture-" + System.currentTimeMillis());
        picture.setFname("spring.jpg");
        picture.setUserId(user.getId());
        picture.setIntro("spring mapper picture");
        picture.setTags("spring,test");
        picture.setUploadTime(new Date());
        picture.setClickNum(0);
        userService.addPicture(picture);
        Assertions.assertNotNull(picture.getId());

        List<Picture> pictures = userService.getUserPictures(user.getId(), 1, 10);
        Assertions.assertFalse(pictures.isEmpty());

        Concern concern = new Concern(user.getId(), user.getId());
        userService.followUser(concern);
        Assertions.assertFalse(userService.getFollows(user.getId()).isEmpty());
        Assertions.assertFalse(userService.getFans(user.getId()).isEmpty());
        userService.unfollowUser(concern);

        Assertions.assertNotNull(userAnnotationMapper.selectAllUsers());
    }
}
