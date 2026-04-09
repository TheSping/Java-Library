package main;

import util.DataStorage;
import util.tool;

import java.io.*;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        DataStorage.load();

        while (true) {
            System.out.println("""
                    Welcome to Library
                    1.查询
                    2.添加图书
                    3.删除图书
                    4.修改图书
                    5.退出系统
                    """);
            int choice = scanner.nextInt();
            scanner.nextLine();

            //查询
            if (choice == 1) {
                System.out.println("请输入要查询的id");
                String id = scanner.nextLine();
                tool.select(id);

            } else if (choice == 2) {   //添加
                System.out.println("请输入要添加的图书信息，按照id，书名，作者的顺序\n输入0结束添加");
                while (scanner.hasNextLine()) {
                    String a = scanner.nextLine();
                    if (a.equals("0")) break;
                    tool.add(a);
                }


            } else if (choice == 3) {   //删除
                System.out.println("请输入要删除的id");
                String id = scanner.nextLine();
                tool.delete(id);

            } else if (choice == 4) {   //修改
                System.out.println("请输入要修改的图书信息，按照id，书名，作者的顺序");
                String a = scanner.nextLine();
                if (a.equals("0")) break;
                tool.change(a);

            } else if (choice == 5) {
                break;
            } else {
                System.out.println("输入错误");
            }
        }

    }

}