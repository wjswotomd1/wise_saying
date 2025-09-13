package com.ll;

import com.ll.system.controller.SystemController;
import com.ll.wies_saying.controller.WiseSayingController;

import java.util.Scanner;

public class App {


    public void run() {
        System.out.println("== 명언 앱 ==");

        SystemController systemController = new SystemController();

        WiseSayingController wiseSayingController = new WiseSayingController();


        while (true) {
            System.out.print("명령) ");
            String command = Container.getScanner().nextLine().trim();

            if (command.equals("종료")) {
                systemController.exit();
                break;
            } else if (command.equals("등록")) {
                wiseSayingController.write();

            } else if (command.equals("목록")) {
                wiseSayingController.list();

            } else if (command.equals("삭제")) {
                wiseSayingController.delete();
            }
        }
    }
}
