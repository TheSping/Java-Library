package util;

import entity.Book;

import java.util.HashMap;

public class tool {
    static HashMap<String, Book> map = new HashMap<>();

    static public String[] dealWith(String value) {
        String[] str = value.split(",|，|\\s+");
        return str;
    }

    static public void add(String value) {
        String[] str = dealWith(value);
        //System.out.println(map);
        if (!isPresent(str[0])) {
            if (str.length < 3) {
                System.out.println(str.length);
                System.out.println("输入不符合规则");
            } else {
                Book book = new Book(str[0], str[1], str[2]);
                map.put(str[0], book);
                System.out.println("添加成功！");
                DataStorage.save();
            }
        } else {
            System.out.println("图书已存在");
        }
    }

    static public void select(String id) {
        if (isPresent(id))
            System.out.println("id：" + map.get(id).id + "\n书名：" + map.get(id).name + "\n作者：" + map.get(id).author);
        else System.out.println("不存在此书");

    }

    static public void delete(String id) {
        if (isPresent(id)) {
            map.remove(id);
            System.out.println("移除完毕");
            DataStorage.save();
        } else System.out.println("不存在此书");
    }

    static public void change(String value) {
        String[] str = dealWith(value);
        if (isPresent(str[0])) {
            map.remove(str[0]);
            Book book = new Book(str[0], str[1], str[2]);
            map.put(str[0], book);
            System.out.println("修改完毕");
            DataStorage.save();
        } else System.out.println("不存在此书");
    }

    static boolean isPresent(String id) {
        if (map.containsKey(id))
            return true;
        else return false;
    }
}
