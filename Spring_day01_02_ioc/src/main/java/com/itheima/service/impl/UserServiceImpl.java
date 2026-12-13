package com.itheima.service.impl;

import com.itheima.dao.BookDao;
import com.itheima.dao.UserDao;
import com.itheima.service.UserService;
import org.springframework.stereotype.Component;

@Component("userService")
public class UserServiceImpl implements UserService {

    private int num;
    private UserDao userDao;
    private BookDao bookDao;
    private String version;

    public void setVersion(String version) {
        this.version = version;
    }

    //对需要进行注入的变量添加set方法
    public void setUserDao(UserDao userDao){
        this.userDao = userDao;
    }

    public void setNum(int num){
        this.num = num;
    }

    public void setBookDao(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public UserServiceImpl() {
    }

    //    public void init(){
//        System.out.println("init..");
//    }
//
//    public void destroy(){
//        System.out.println("destroy..");
//    }
    public void save() {
        System.out.println("user service running..." + num);
        userDao.save();
        bookDao.save();
    }
}
