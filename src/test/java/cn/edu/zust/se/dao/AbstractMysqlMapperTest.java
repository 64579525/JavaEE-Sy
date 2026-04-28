package cn.edu.zust.se.dao;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class AbstractMysqlMapperTest {

    protected SqlSessionFactory sqlSessionFactory;

    @BeforeAll
    void initSessionFactory() throws IOException {
        Properties properties = loadDbProperties();
        String url = properties.getProperty("db.url", "");
        Assumptions.assumeFalse(url.contains("your_database"), "db.properties still uses placeholder database settings");

        try (Reader reader = openReader("mybatis-config.xml", Paths.get("src", "main", "resources", "mybatis-config.xml"))) {
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        }
    }

    private Properties loadDbProperties() throws IOException {
        Properties properties = new Properties();
        try (InputStream inputStream = openInputStream("db.properties", Paths.get("src", "main", "resources", "db.properties"))) {
            properties.load(inputStream);
        }
        return properties;
    }

    private InputStream openInputStream(String resourceName, Path fallbackPath) throws IOException {
        try {
            return Resources.getResourceAsStream(resourceName);
        } catch (IOException ignored) {
            return new FileInputStream(fallbackPath.toFile());
        }
    }

    private Reader openReader(String resourceName, Path fallbackPath) throws IOException {
        try {
            return Resources.getResourceAsReader(resourceName);
        } catch (IOException ignored) {
            return Files.newBufferedReader(fallbackPath, StandardCharsets.UTF_8);
        }
    }
}
