package com.hoooooo;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ATM {
    //账户集合容器
    private ArrayList<Account> accounts = new ArrayList<>();
    //扫描器
    private Scanner sc = new Scanner(System.in);

    //记录登录的账户
    private Account loginAcc = new Account();

    /**
     * 启动ATM系统 展示欢迎界面
     */
    public void start() {
        while (true) {
            //选中代码后cmd+alt+t 快速添加if  while等语句
            System.out.println("===欢迎您进入到了ATM系统");
            System.out.println("1. 用户登录");
            System.out.println("2. 用户开户");
            System.out.println("请选择: ");
            //接收用户输入的数字
            int command = sc.nextInt();
            switch (command) {
                case 1:
                    //用户登录
                    login();
                    break;
                case 2:
                    //用户开户
                    createAccount();
                    break;
                default:
                    System.out.println("没有该操作");
            }
        }
    }

    /**
     * 完成用户登录操作
     */
    private void login() {
        System.out.println("===系统登录===");
        //1.判断系统中是否存在账户对象,存在才能登录,如果不存在,我们之间结束登录操作
        if (accounts.isEmpty()) {
            System.out.println("当前系统中无任何账户,请先创建账户再登录~~~");
            return;//直接跳出登录操作
        }
        while (true) {
            //2.系统存在账号对象,可以开始进行登录操作
            System.out.println("请输入您的登录卡号");
            String cardId = sc.next();
            //3.判断这个卡号是否存在啊
            Account acc = getAccountByCardId(cardId);
            if (acc == null) {
                //说明卡号不存在
                System.out.println("您输入的卡号不存在,请确认~~");

            } else {
                while (true) {
                    //卡号存在,接着让用户输入密码
                    System.out.println("请输入登录密码");
                    String passWord = sc.next();

                    //4.判断密码是否正确
                    if (acc.getPassWord().equals(passWord)) {
                        //密码正确,登陆成功
                        System.out.println("恭喜您," + acc.getUserName() + "成功登录了系统,您的卡号是:" + acc.getCardId());

                        //记住登录的账户
                        loginAcc = acc;

                        //开发登录后续功能
                        //展示登录后的操作界面
                        showUserCommand();
                        return;//跳出并结束当前登录方法

                    } else {
                        System.out.println("您输入的密码不正确,请检查!");
                    }
                }
            }
        }

    }

    /**
     * 展示登录后的操作界面
     */
    private void showUserCommand() {
        while (true) {
            System.out.println(loginAcc.getUserName() + "您可以选择如下功能,进行账户的处理 ===");
            System.out.println("1.查询账户");
            System.out.println("2.存款");
            System.out.println("3.取款");
            System.out.println("4.转账");
            System.out.println("5.密码修改");
            System.out.println("6.退出");
            System.out.println("7.注销当前账户");
            System.out.println("请选择要使用的功能序号:");
            int command = sc.nextInt();
            switch (command) {
                case 1:
                    //查询账户
                    showLoginAccount();
                    break;
                case 2:
                    //存款
                    depositMoney();
                    break;
                case 3:
                    //取款
                    drawMoney();
                    break;
                case 4:
                    //转账
                    transferMoney();
                    break;
                case 5:
                    //密码修改
                    updatePassWord();
                    //跳到欢迎界面
                    return;

                case 6:
                    //退出
                    System.out.println(loginAcc.getUserName() + "您退出系统成功!");
                    return;//跳出并结束当前方法
                case 7:
                    //注销当前账户
                    //销户成功
                    if (deleteAccount()) {
                        //销户成功了,回到欢迎界面
                        return;
                    }
                    break;
                default:
                    System.out.println("您当前选择的操作是不存在的,请重新选择~~~");
            }
        }
    }

    /**
     * 修改密码
     */
    private void updatePassWord() {
        System.out.println("===账户密码修改操作===");
        while (true) {
            //1.提醒用户认证当前密码
            System.out.println("请输入您当前账户的密码:");
            String passWord = sc.next();

            //2.认证当前密码是否正确
            if (loginAcc.getPassWord().equals(passWord)) {
                //认证通过
                while (true) {
                    //3.修改新密码
                    System.out.println("请您输入新密码:");
                    String newPassWord = sc.next();

                    System.out.println("请您再次输入新密码:");
                    String okPassWord = sc.next();

                    //4.判断2次,密码是否一致
                    if (okPassWord.equals(newPassWord)) {
                        //真正开始修改密码
                        loginAcc.setPassWord(okPassWord);
                        System.out.println("恭喜你,密码修改成功!!!");
                        return;
                    } else {
                        System.out.println("您输入的两次密码不一致,");
                    }
                }
            } else {
                System.out.println("您当前输入的密码不正确");
            }
        }
    }

    /**
     * 销户操作 销户成功返回true
     */
    private boolean deleteAccount() {
        System.out.println("===进行销户操作===");
        //1.问问用户是否确定要销户
        System.out.println("请问您确定销户吗? y/n");
        String command = sc.next();
        if (command.equals("y")) {//确定销户
            //2.判断用户的账户是否有钱,
            if (loginAcc.getMoney() == 0) {
                //真的销户了
                accounts.remove(loginAcc);//移除
                System.out.println("您好,您的账户成功销户!!!!");
                return true;
            } else {
                System.out.println("对不起,您的账户中有存款,不能销户");
                return false;
            }
        }
        System.out.println("好的,您的账户保留");
        return false;
    }


    /**
     * 取钱
     */
    private void drawMoney() {
        System.out.println("===取钱操作===");
        //1.判断账户余额是否大于100元,如果不够100元,就不让用户取钱
        if (loginAcc.getMoney() < 100) {
            System.out.println("您的账户余额不足100元,不允许取钱~~~");
            return;
        }
        //2.让用户输入取钱金额
        while (true) {
            System.out.println("请您输入取款金额:");
            double money = sc.nextDouble();

            //3.判断账户余额是否足够
            if (loginAcc.getMoney() >= money) {
                //账户中的余额是足够的
                //4.判断当前取款金额是否超过了每次限额
                if (money > loginAcc.getLimit()) {
                    System.out.println("您当前取款金额超过了每次限额,您每次最多可取:" + loginAcc.getLimit());
                } else {
                    //代表可以开始取钱了,更新当前账户的余额即可
                    //把总钱数-取走的钱
                    loginAcc.setMoney(loginAcc.getMoney() - money);
                    System.out.println("您取款:" + money + "成功,取款后您余额:" + loginAcc.getMoney());
                    break;//结束当前循环
                }

            } else {
                //不足可以让用户继续执行取款金额操作
                System.out.println("余额不足,您的账户中的余额是:" + loginAcc.getMoney());
            }
        }
    }

    /**
     * 存钱
     */
    private void depositMoney() {
        System.out.println("===存钱操作===");
        System.out.println("请输入您要存款金额:");
        double money = sc.nextDouble();//

        //更新当前登录的账户余额 原来的钱+要存的钱
        loginAcc.setMoney(loginAcc.getMoney() + money);
        System.out.println("恭喜您,您存钱:" + money + "成功,存钱后的余额是:" + loginAcc.getMoney());
    }

    /**
     * 转账
     */
    private void transferMoney() {
        System.out.println("===用户转账===");
        //1.判断系统重是否存在其他账户
        if (accounts.size() < 2) {
            System.out.println("当前系统中只有你一个账户,无法为其他账户转账~~~");
            return;
        }
        //2.判断子的账户是否有钱
        if (loginAcc.getMoney() == 0) {
            System.out.println("自己都没钱,就别转了");
            return;
        }
        //3.真正开始转账了
        while (true) {
            System.out.println("请输入要转账的对方账号:");
            String carId = sc.next();

            //4.判断这个卡号是否正确啊?
            Account acc = getAccountByCardId(carId);
            if (acc == null) {
                System.out.println("输入对方的卡号不存在~~~");

            } else {
                //对方账号存在,继续认证用户姓氏
                String name = "*" + acc.getUserName().substring(1);

                System.out.println("请您输入[" + name + "]姓氏:");
                String preName = sc.next();
                //5.判断这个姓氏是否正确
                if (acc.getUserName().startsWith(preName)) {
                    while (true) {
                        //认证通过了 真正转账了
                        System.out.println("请您输入转账给对方的金额");
                        double money = sc.nextDouble();
                        //6.判断这个金额是否没有超过自己的余额
                        if (loginAcc.getMoney() >= money) {
                            //金额没有超过 可以转了
                            //更新自己账户余额
                            loginAcc.setMoney(loginAcc.getMoney() - money);
                            //更新对方的账户余额
                            acc.setMoney(acc.getMoney() + money);
                            System.out.println("恭喜你,转账成功!!!");
                            return;//直接跳出转账方法

                        } else {
                            System.out.println("您余额不足,无法给对方转这么多钱,最多可转" + loginAcc.getMoney());
                        }
                    }
                } else {
                    System.out.println("对不起,您认证的姓氏有问题~~~");
                }
            }
        }
    }


    /**
     * 展示当前登录的账户信息
     */
    private void showLoginAccount() {
        System.out.println("===当前您的账户信息如下:===");
        System.out.println("卡号:" + loginAcc.getCardId());
        System.out.println("户主:" + loginAcc.getUserName());
        System.out.println("性别:" + loginAcc.getSex());
        System.out.println("余额:" + loginAcc.getMoney());
        System.out.println("每次取现额度" + loginAcc.getLimit());
    }


    /**
     * 完成用户开户操作
     */
    private void createAccount() {
        System.out.println("===系统开户操作===");
        //1.创建一个账户对象,用于封装用户的开户信息
        Account acc = new Account();

        //2.需要用户输入自己的开户信息,赋值给账户对象
        System.out.println("请输入您的账户名称:");
        String name = sc.next();
        acc.setUserName(name);

        char sex = 0;//"男"

        while (true) {
            System.out.println("请输入您的性别:");
            sex = sc.next().charAt(0);
            if (sex == '男' || sex == '女') {
                acc.setSex(sex);
                break;
            } else {
                System.out.println("您输入的性别有误~只能是男或者女");
            }
        }
        System.out.println("请输入您的账户密码:");
        String passWord = sc.next();

        System.out.println("请再次输入您的账户密码:");
        String okPassword = sc.next();
        if (passWord.equals(okPassword)) {
            acc.setPassWord(okPassword);
        } else {
            System.out.println("您输入的2次密码不一致,请您确认!");
        }

        System.out.println("请输入您的取现额度:");
        double limit = sc.nextDouble();
        acc.setLimit(limit);

        //重点 我们需要为这个账号生成一个卡号(由系统自动生成,8位数字显示,不能与其他账号卡号重复)
        String newCard = createCardId();
        acc.setCardId(newCard);
        //3.把这个账户对象,存入到账户集合中去
        accounts.add(acc);
        System.out.println("恭喜您," + acc.getUserName() + "开户成功,您的卡号是:" + acc.getCardId());
    }

    /**
     * 返回一个由系统自动生成,8位数字显示,不能与其他账号卡号重复
     */
    private String createCardId() {
        while (true) {
            //1.定义一个String类型的变量记住8位数字作为一个卡号
            StringBuilder cardId = new StringBuilder();
            //2.使用循环,循环8次,每次产生一个随机数给cardId连起来
            Random r = new Random();
            for (int i = 0; i < 8; i++) {
                int data = r.nextInt(10);
                cardId.append(data);
            }
            //3.判断cardId中记住的卡号,是否与其他账号卡号重复了,没有重复才可以做新的卡号返回
            Account acc = getAccountByCardId(cardId.toString());
            if (acc == null) {
                //说明cardDI没有找到账户对象,因此cardId没有与其他账号的卡号重复,可以返回它作为一个新卡号
                return cardId.toString();
            }
        }
    }

    /**
     * 根据卡号查询账户对象返回 accounts = [c1,c2,c3...]
     */
    private Account getAccountByCardId(String cardId) {
        // 遍历全部的账户对象
        for (Account acc : accounts) {
            //集合调用get方法根据索引i
            //判断这个账号对象acc中的卡号是否要找的卡号
            if (acc.getCardId().equals(cardId)) {
                return acc;
            }
        }
        return null;//查无此账户,
    }

}
