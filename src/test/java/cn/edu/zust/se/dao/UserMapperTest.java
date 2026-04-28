package cn.edu.zust.se.dao;

import cn.edu.zust.se.model.Concern;
import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;
import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

class UserMapperTest extends AbstractMysqlMapperTest {

    @Test
    void xmlMapperCrudFlowWorks() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            UserMapper mapper = sqlSession.getMapper(UserMapper.class);

            User user = new User();
            user.setUsername("xml_user_" + System.currentTimeMillis());
            user.setPassword("123456");
            user.setName("XML Test User");
            user.setRegistTime(new Date());
            user.setEmail("xml@test.com");
            user.setStatus(1);
            mapper.insertUser(user);
            Assertions.assertNotNull(user.getId());

            user.setCity("Hangzhou");
            mapper.updateUser(user);
            User updated = mapper.selectUserById(user.getId());
            Assertions.assertEquals("Hangzhou", updated.getCity());

            Picture picture = new Picture();
            picture.setName("xml-picture-" + System.currentTimeMillis());
            picture.setFname("xml.jpg");
            picture.setUserId(user.getId());
            picture.setIntro("xml mapper test picture");
            picture.setTags("xml,test");
            picture.setUploadTime(new Date());
            picture.setClickNum(0);
            mapper.insertPicture(picture);
            Assertions.assertNotNull(picture.getId());

            List<Picture> pictures = mapper.selectUserPictures(user.getId(), 0, 10);
            Assertions.assertFalse(pictures.isEmpty());

            mapper.insertConcern(new Concern(user.getId(), user.getId()));
            Assertions.assertFalse(mapper.selectFollows(user.getId()).isEmpty());
            mapper.deleteConcern(new Concern(user.getId(), user.getId()));

            mapper.deletePicturesByUserId(user.getId());
            mapper.deleteConcernsByUserId(user.getId());
            mapper.deleteUserById(user.getId());
            sqlSession.commit();
        }
    }
}
