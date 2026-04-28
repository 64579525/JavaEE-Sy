package cn.edu.zust.se.demo;

import cn.edu.zust.se.config.MyBatisSessionFactory;
import cn.edu.zust.se.dao.UserMapper;
import cn.edu.zust.se.model.Concern;
import cn.edu.zust.se.model.Picture;
import cn.edu.zust.se.model.User;
import cn.edu.zust.se.service.UserServiceImpl;
import org.apache.ibatis.session.SqlSession;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class UserServiceDemo {

    public static void main(String[] args) {
        try (SqlSession sqlSession = MyBatisSessionFactory.openSession(false);
             Scanner scanner = new Scanner(System.in)) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            UserServiceImpl userService = new UserServiceImpl(userMapper);

            while (true) {
                printMenu();
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1":
                            addUserByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "2":
                            listUsers(userService);
                            break;
                        case "3":
                            updateUserByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "4":
                            deleteUserByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "5":
                            addPictureByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "6":
                            listUserPicturesByInput(scanner, userService);
                            break;
                        case "7":
                            followUserByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "8":
                            unfollowUserByInput(scanner, userService);
                            sqlSession.commit();
                            break;
                        case "9":
                            listFansByInput(scanner, userService);
                            break;
                        case "10":
                            listFollowsByInput(scanner, userService);
                            break;
                        case "0":
                            System.out.println("退出程序");
                            return;
                        default:
                            System.out.println("无效选项，请重新输入");
                    }
                } catch (Exception e) {
                    sqlSession.rollback();
                    System.out.println("操作失败: " + e.getMessage());
                    e.printStackTrace();
                }
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printMenu() {
        System.out.println("==== UserServiceDemo ====");
        System.out.println("1. 添加用户");
        System.out.println("2. 列出所有用户");
        System.out.println("3. 修改用户");
        System.out.println("4. 删除用户");
        System.out.println("5. 为用户添加图片");
        System.out.println("6. 查询用户图片");
        System.out.println("7. 关注用户");
        System.out.println("8. 取消关注");
        System.out.println("9. 查询粉丝列表");
        System.out.println("10. 查询关注列表");
        System.out.println("0. 退出");
        System.out.print("请选择功能: ");
    }

    private static void addUserByInput(Scanner scanner, UserServiceImpl userService) {
        User user = new User();
        System.out.print("用户名 username: ");
        user.setUsername(scanner.nextLine().trim());

        System.out.print("密码 password: ");
        user.setPassword(scanner.nextLine().trim());

        System.out.print("昵称 name: ");
        user.setName(scanner.nextLine().trim());

        System.out.print("简介 intro: ");
        user.setIntro(scanner.nextLine().trim());

        System.out.print("性别 gender(男/女/未知，或 1/0/2): ");
        user.setGender(readGender(scanner));

        System.out.print("省份 province: ");
        user.setProvince(scanner.nextLine().trim());

        System.out.print("城市 city: ");
        user.setCity(scanner.nextLine().trim());

        System.out.print("类型 type(普通用户/管理员，或 0/1): ");
        user.setType(readType(scanner));

        System.out.print("邮箱 email: ");
        user.setEmail(scanner.nextLine().trim());

        System.out.print("手机号 mobile: ");
        user.setMobile(scanner.nextLine().trim());

        System.out.print("QQ: ");
        user.setQq(scanner.nextLine().trim());

        System.out.print("状态 status(正常/禁用，或 1/0): ");
        user.setStatus(readStatus(scanner));

        user.setRegistTime(new Date());
        userService.addUser(user);
        System.out.println("添加成功: " + user);
    }

    private static void listUsers(UserServiceImpl userService) {
        System.out.println("当前所有用户:");
        userService.listUsers().forEach(System.out::println);
    }

    private static void updateUserByInput(Scanner scanner, UserServiceImpl userService) {
        System.out.print("请输入要修改的用户 id: ");
        int userId = Integer.parseInt(scanner.nextLine().trim());
        User user = userService.getUserById(userId);
        if (user == null) {
            System.out.println("用户不存在, id=" + userId);
            return;
        }

        System.out.print("新的昵称 name，直接回车表示不改 [" + safe(user.getName()) + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            user.setName(name);
        }

        System.out.print("新的城市 city，直接回车表示不改 [" + safe(user.getCity()) + "]: ");
        String city = scanner.nextLine().trim();
        if (!city.isEmpty()) {
            user.setCity(city);
        }

        System.out.print("新的简介 intro，直接回车表示不改 [" + safe(user.getIntro()) + "]: ");
        String intro = scanner.nextLine().trim();
        if (!intro.isEmpty()) {
            user.setIntro(intro);
        }

        userService.updateUser(user);
        System.out.println("修改成功: " + userService.getUserById(userId));
    }

    private static void deleteUserByInput(Scanner scanner, UserServiceImpl userService) {
        System.out.print("请输入要删除的用户 id: ");
        int userId = Integer.parseInt(scanner.nextLine().trim());
        int rows = userService.deleteUser(userId);
        System.out.println("删除完成, 影响行数=" + rows);
    }

    private static void addPictureByInput(Scanner scanner, UserServiceImpl userService) {
        Picture picture = new Picture();

        System.out.print("所属用户 id: ");
        picture.setUserId(Integer.parseInt(scanner.nextLine().trim()));

        System.out.print("图片名称 name: ");
        picture.setName(scanner.nextLine().trim());

        System.out.print("文件名 fname: ");
        picture.setFname(scanner.nextLine().trim());

        System.out.print("图片简介 intro: ");
        picture.setIntro(scanner.nextLine().trim());

        System.out.print("图片标签 tags: ");
        picture.setTags(scanner.nextLine().trim());

        picture.setUploadTime(new Date());
        picture.setClickNum(0);
        userService.addPicture(picture);
        System.out.println("添加图片成功: " + picture);
    }

    private static void listUserPicturesByInput(Scanner scanner, UserServiceImpl userService) {
        System.out.print("请输入用户 id: ");
        int userId = Integer.parseInt(scanner.nextLine().trim());
        List<Picture> pictures = userService.getUserPictures(userId, 1, 20);
        if (pictures.isEmpty()) {
            System.out.println("该用户暂无图片");
            return;
        }
        pictures.forEach(System.out::println);
    }

    private static void followUserByInput(Scanner scanner, UserServiceImpl userService) {
        Concern concern = readConcern(scanner);
        int rows = userService.followUser(concern);
        System.out.println("关注完成, 影响行数=" + rows);
    }

    private static void unfollowUserByInput(Scanner scanner, UserServiceImpl userService) {
        Concern concern = readConcern(scanner);
        int rows = userService.unfollowUser(concern);
        System.out.println("取消关注完成, 影响行数=" + rows);
    }

    private static void listFansByInput(Scanner scanner, UserServiceImpl userService) {
        System.out.print("请输入用户 id: ");
        int userId = Integer.parseInt(scanner.nextLine().trim());
        List<User> fans = userService.getFans(userId);
        if (fans.isEmpty()) {
            System.out.println("该用户暂无粉丝");
            return;
        }
        fans.forEach(System.out::println);
    }

    private static void listFollowsByInput(Scanner scanner, UserServiceImpl userService) {
        System.out.print("请输入用户 id: ");
        int userId = Integer.parseInt(scanner.nextLine().trim());
        List<User> follows = userService.getFollows(userId);
        if (follows.isEmpty()) {
            System.out.println("该用户暂无关注对象");
            return;
        }
        follows.forEach(System.out::println);
    }

    private static Integer readOptionalInt(Scanner scanner) {
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? null : Integer.parseInt(value);
    }

    private static Concern readConcern(Scanner scanner) {
        System.out.print("请输入关注发起人 id: ");
        int concernerId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("请输入被关注用户 id: ");
        int concernedId = Integer.parseInt(scanner.nextLine().trim());
        return new Concern(concernerId, concernedId);
    }

    private static Integer readGender(Scanner scanner) {
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            return null;
        }
        switch (value) {
            case "男":
            case "1":
                return 1;
            case "女":
            case "0":
                return 0;
            case "未知":
            case "2":
                return 2;
            default:
                throw new IllegalArgumentException("gender 只支持 男/女/未知 或 1/0/2");
        }
    }

    private static Integer readType(Scanner scanner) {
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            return null;
        }
        switch (value) {
            case "普通用户":
            case "0":
                return 0;
            case "管理员":
            case "1":
                return 1;
            default:
                throw new IllegalArgumentException("type 只支持 普通用户/管理员 或 0/1");
        }
    }

    private static Integer readStatus(Scanner scanner) {
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            return null;
        }
        switch (value) {
            case "禁用":
            case "0":
                return 0;
            case "正常":
            case "1":
                return 1;
            default:
                throw new IllegalArgumentException("status 只支持 正常/禁用 或 1/0");
        }
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}
