package cn.edu.zust.se.dao;

import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UserAnnotationMapperTest extends AbstractMysqlMapperTest {

    @Test
    void annotationMapperQueriesWork() {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            UserAnnotationMapper mapper = sqlSession.getMapper(UserAnnotationMapper.class);
            Assertions.assertNotNull(mapper.selectAllUsers());
            Assertions.assertNotNull(mapper.findUsersByName("test"));
        }
    }
}
