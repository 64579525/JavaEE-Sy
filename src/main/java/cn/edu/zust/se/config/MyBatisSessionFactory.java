package cn.edu.zust.se.config;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class MyBatisSessionFactory {
    private static final SqlSessionFactory SQL_SESSION_FACTORY = buildSessionFactory();

    private MyBatisSessionFactory() {
    }

    public static SqlSession openSession(boolean autoCommit) {
        return SQL_SESSION_FACTORY.openSession(autoCommit);
    }

    private static SqlSessionFactory buildSessionFactory() {
        try (Reader reader = openReader()) {
            return new SqlSessionFactoryBuilder().build(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load mybatis-config.xml", e);
        }
    }

    private static Reader openReader() throws IOException {
        try {
            return Resources.getResourceAsReader("mybatis-config.xml");
        } catch (IOException ignored) {
            return Files.newBufferedReader(
                    Paths.get("src", "main", "resources", "mybatis-config.xml"),
                    StandardCharsets.UTF_8
            );
        }
    }
}
