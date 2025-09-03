package com.itheima;

import com.itheima.mapper.UserMapper;
import com.itheima.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.util.List;

@SpringBootTest //SpringBoot单元测试注解 - 当前类中的测试方法运行时，会启动springboot项目 - 创建IOC容器
class SpringbootMybatisQuickstartApplicationTests {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private DataSource dataSource;

    @Test
    public void testFindAll() {
        List<User> userList = userMapper.findAll();
        userList.forEach(System.out::println);
    }

    @Test
    public void testDeleteById() {
        Integer lines = userMapper.deleteById(1);
        System.out.println("被刪除的记录数：" + lines);
    }

    @Test
    public void testInsert() {
        User user = new User(null,"zhaomin","666888","赵敏", 18);
        userMapper.insert(user);
    }

    @Test
    public void testUpdate() {
        User user = new User(4,"daqiao","123456","大乔", 26);
        userMapper.update(user);
    }

    @Test
    public void testFindByUsernameAndPassword(){
        User user = userMapper.findByUsernameAndPassword("daqiao", "123456");
        System.out.println("testFindByUsernameAndPassword, user = " + user);
    }
}
