package com.itheima2;

public class thirdphone extends secondphone{
    @Override
    public void call() {
        System.out.println("升级为视频通话");
        System.out.println("发短信");
    }
    public void playgame(){
        System.out.println("玩游戏");
    }
}
