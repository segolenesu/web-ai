//package com.itheima;
//
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.ValueSource;
//
//public class UserServiceTest {
//    private UserService userService;
//
////    方法必须是public void xxx() {};
//    @BeforeEach
//    public void setUp() {
//        userService = new UserService();
//    }
//    @Test
//    public void testGetAge() {
//        userService.getAge("330302200003271011");
//    }
//
//    @Test
//    public void testGenderwithAssert() {
//        String gender = userService.getGender("330302200003271011");
//        // 断言
//        Assertions.assertEquals("男",gender,"性别获取逻辑有问题");
//    }
//
//    @Test
//    @DisplayName(("获取性别-null值测试"))
//    public void testGenderwithAssert2() {
//        // 断言
//        Assertions.assertThrows(IllegalArgumentException.class,()->{
//            userService.getGender(null);},
//            "性别获取逻辑有问题，李四应该抛出异常"
//        );
//    }
//
//    @ParameterizedTest
//    @ValueSource(strings = {
//            "330302200003271031",
//            "330302200003271051",
//            "330302200003271071"
//    })
//    public void testGetGender2(String idCard){
//        String gender = userService.getGender(idCard);
//        // 断言
//        Assertions.assertEquals("男",gender);
//    }
//
//    @ParameterizedTest
//    @DisplayName("获取性别-参数化测试")
//    @ValueSource(strings = {
//            "330302200003271011",
//            "330302200003271021"
//    })
//    public void testGetGender_Parameterized(String idCard) {
//        String expectedGender = idCard.charAt(16) % 2 == 1 ? "男" : "女";
//        String actualGender = userService.getGender(idCard);
//        // 断言
//        Assertions.assertEquals(expectedGender, actualGender, "性别获取逻辑有问题");
//    }
//}
