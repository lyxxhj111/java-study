package ui;

import domain.user;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class yemian {

        public void state(){
            ArrayList<user> list=new ArrayList<>();
            while(true){
                System.out.println("╔════════════════════════════════╗");
                System.out.println("    🎮 欢迎来到文字格斗游戏 🎮   ");
                System.out.println("╚════════════════════════════════╝");
                System.out.println("请选择操作：1登录 2注册 3 忘记密码 4退出 ");
                Scanner sc=new Scanner(System.in);
                String a=sc.next();
                switch(a){
                    case "1"->denglu(list);
                    case "2"->{
                        if(!zhuce(list)){
                            continue;
                        }
                    }
                    case "3"-> forgotpassword(list);
                    case "4"->{
                        System.out.println("已退出游戏");
                        System.exit(0);
                    }
                }

            }
        }
        public boolean zhuce(ArrayList<user> list){
            System.out.println("用户选择了注册操作！");
            user u=new user();
            Scanner sc=new Scanner(System.in);
            while(true){
                System.out.println("请输入用户名：");
                String username=sc.next();
                if(!checklen(3,16,username)){
                    System.out.println("用户名长度不符合要求");
                    continue;
                }
                if(!checkusername(username)){
                    System.out.println("用户名只能由字母、数字组成，不能是纯数字");
                    continue;
                }
                if(realname(list,username)){
                    System.out.println("用户名已存在");
                    return false;
                }
                u.setUsername(username);
                break;
            }
            while(true){
                System.out.println("请第一次输入密码：");
                String password1=sc.next();
                System.out.println("请再次输入密码：");
                String password2=sc.next();
                if(!checklen(3,8,password1)){
                    System.out.println("密码长度不符合要求");
                    continue;
                }
                if(!checkpassword(password1)){
                    System.out.println("密码只能由字母、数字组成,不能有其他字母");
                    continue;
                }
                if(!password1.equals(password2)){
                    System.out.println("两次输入的密码不一致");
                    continue;
                }
                u.setPassword(password1);
                break;
            }
            while(true){
                System.out.println("请输入手机号：");
                String  phone=sc.next();
//                手机号规则：纯数字，长度11位，只能以数字1为开头
                if(checkphone(phone)){
                    u.setPhone(phone);
                    break;
                }else{
                    System.out.println("手机号格式错误");
                    continue;
                }
            }
            list.add(u);
            System.out.println("用户"+u.getUsername()+"注册成功！");
            return true;
        }
        public void denglu(ArrayList<user> list){
            System.out.println("用户选择了登录操作！");
            Scanner sc=new Scanner(System.in);
            while (true) {
                System.out.println("请输入用户名");
                String username=sc.next();
                if(!realname(list,username)){
                    System.out.println("用户名未注册，请先注册");
                    return;
                }
                int index=findindex(list,username);
                user u = list.get(index);
                if (!u.getStatus()) {
                    System.out.println("用户"+username+"已禁用,请联系黑马程序员官方客服：XXX-XXXXX");
                    return;
                }
                for (int i = 0; i < 3; i++) {
                    System.out.println("请输入密码：");
                    String password=sc.next();
                    while (true) {
                        System.out.print("验证码为");
                        String realcode=getCode();
                        System.out.println(realcode);
                        System.out.println("请输入验证码");
                        String code=sc.next();
                        if(code.equals(realcode)){
                            System.out.println("验证码输入正确");
                            break;
                        }else{
                            System.out.println("验证码输入错误");
                            continue;
                        }
                    }
                    String realpassword = u.getPassword();
                    if(password.equals(realpassword)){
                        System.out.println("登录成功！");
                        FightGame fg=new FightGame();
                        fg.gameStart(username);
                        break;
                    }else{
                        System.out.println("密码输入错误");
                        if(i==2){
                            u.setStatus(false);
                            System.out.println("用户"+username+"已锁定,请联系黑马程序员官方客服：XXX-XXXXX");
                            return;
                        }else{
                            System.out.println("密码输入错误，还剩下"+(2-i)+"次机会");
                        }
                    }
                }

            }

        }

//    选择3，进入忘记密码操作
//    输入用户名，查询用户名是否存在
//    不存在：提示当前用户名未注册
//    存在：输入手机号，并验证
//    手机号正确，输入新密码
//            修改密码
        public void forgotpassword(ArrayList< user> list){
            System.out.println("用户选择了忘记密码操作！");
            Scanner sc=new Scanner(System.in);

                System.out.println("请输入用户名，查询用户是否存在");
                String username=sc.next();
                if(!realname(list,username)){
                    System.out.println("用户名未注册");
                    return;
            }else{
                    System.out.println("请输入手机号");
                    String phone=sc.next();
                    int index=findindex(list,username);
                    if(phone.equals(list.get(index).getPhone())){
                        System.out.println("手机号正确,请输入新密码！");
                        while(true){
                            System.out.println("请第一次输入密码：");
                            String password1=sc.next();
                            System.out.println("请再次输入密码：");
                            String password2=sc.next();
                            if(!checklen(3,11,password1)){
                                System.out.println("密码长度不符合要求");
                                continue;
                            }
                            if(!checkpassword(password1)){
                                System.out.println("密码只能由字母、数字组成,不能有其他字母");
                                continue;
                            }
                            if(!password1.equals(password2)){
                                System.out.println("两次输入的密码不一致");
                                continue;
                            }
                            list.get(index).setPassword(password1);
                            System.out.println("密码修改成功！");
                            break;
                        }
                    }else{
                        System.out.println("手机号错误，请重新选择！");
                        return;
                    }
                }
        }
//        判断数字字母特殊符号的个数
        public int[] countlen(String str){
            int countstr=0;
            int countnum=0;
            int countother=0;

            for (int i = 0; i < str.length(); i++) {
                char c=str.charAt(i);
                if(c>='0'&&c<='9'){
                countnum++;
                }else if((c>='a'&&c<='z')||(c>='A'&&c<='Z')){
                    countstr++;
                }else{
                    countother++;
                }
            }
            return new int[]{countstr,countnum,countother};
        }

//       看是不是在指定长度内
    public boolean checklen(int minlen,int maxlen,String str){
        return str.length()>=minlen && str.length()<=maxlen;
    }
//    判断用户名字符各个个数
    public boolean checkusername(String username){
        int[] len = countlen(username);
//        0索引是字母个数 1索引是数字个数 2索引是特殊字符个数;
        return len[0]>0&&len[1]>=0&&len[2]==0;
    }
//    判断用户名在集合当中是否包含
    public boolean realname( ArrayList<user> list,String username){
        for (int i = 0; i < list.size(); i++) {
            user u = list.get(i);
            if(u.getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }
//    判断密码字符各个个数
    public boolean  checkpassword(String password){
            int[] len = countlen(password);
//         只能是字母加数字的组合，不能有其他字母
        return len[0]>0&&len[1]>0&&len[2]==0;
    }

//    判断已有的用户名在第几个索引
    public int findindex(ArrayList<user> list,String username) {

        for (int i = 0; i < list.size(); i++) {
            user u=list.get(i);
            if (u.getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }
//    判断手机号格式是否正确
    public boolean checkphone(String phone){
            int[] len = countlen(phone);
            return phone.length()==11&&phone.charAt(0)=='1'&&len[0]==0&&len[1]>0&&len[2]==0;
    }

//    生成随机验证码
    public static String getCode(){
        ArrayList<Character> list=new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char)('a'+i));
        }
        for (int i = 0; i < 26; i++) {
            list.add((char)('A'+i));
        }
        Random r=new Random();
        StringBuilder sb=new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            sb.append(list.get(r.nextInt(list.size())));
        }
        sb.append(r.nextInt(10));
        char [] arr = sb.toString().toCharArray();
        char temp=arr[arr.length-1];
        arr[arr.length-1]=arr[r.nextInt(arr.length-1)];
        arr[r.nextInt(arr.length-1)]=temp;
        return new String(arr);
    }


















    }
