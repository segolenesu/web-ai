package com.itheima.mapper;

import com.itheima.pojo.User;
import com.mysql.cj.x.protobuf.MysqlxCrud;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper //应用程序会自动为UserMapper接口创建一个UserMapper实现类对象（代理对象），并存入IOC容器成为bean对象
public interface UserMapper {
//    @Select("Select * from user")
    public List<User> findAll();

//    @Delete("delete from user where id = #{id}")
    public Integer deleteById(Integer id);

    @Insert("insert into user(username,password,name,age) values (#{username}, #{password}, #{name}, #{age})") //占位的是对象的属性名，不是表的字段名
    public void insert(User user);

    @Update("update user set username = #{username}, password = #{password}, name = #{name}, age = #{age} where id = #{id}")
    public void update(User user);

//    基于官方骨架创建的springboot项目中，接口编译时会保留方法形参名，@Param注解可以省略
    @Select("Select * from user where username = #{username} and password = #{password}")
    public User findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

}
