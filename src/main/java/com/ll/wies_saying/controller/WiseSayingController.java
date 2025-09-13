package com.ll.wies_saying.controller;

import com.ll.Container;
import com.ll.wies_saying.entity.WiseSaying;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WiseSayingController {

    int lastWiseSayingId;

    List<WiseSaying> wiseSayings;

    public WiseSayingController() {
        this.lastWiseSayingId = 1;
        this.wiseSayings = new ArrayList<>();
    }

    public void write() {
        System.out.print("명언 : ");
        String content = Container.getScanner().nextLine().trim();
        System.out.print("작가 : ");
        String authorName = Container.getScanner().nextLine().trim();
        System.out.println(lastWiseSayingId + "번 명언이 등록되었습니다.");
        wiseSayings.add(new WiseSaying(lastWiseSayingId, content, authorName));
        lastWiseSayingId++;
    }

    public void list() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("===============================================");
        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            System.out.println(wiseSayings.get(i).toString());
        }
    }

    public void delete() {

        System.out.print("id = ");
        int delete = Container.getScanner().nextInt();

        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            if (wiseSayings.get(i).getId() == delete) {
                wiseSayings.remove(i);
                System.out.println(delete + "번 명언이 삭제 되었습니다.");
            }
        }
    }
}
