
import com.itheima.ui.FightingGame;
import com.itheima.ui.Login;

public class App {
    public static void main(String[] args) {
       // App 启动类
       // 这个类只负责启动整个程序，里面不写任何业务逻辑

       // 启动登录注册页面
    //    Login l = new Login();
    //    l.start();

    FightingGame fg = new FightingGame();
    fg.gameStart("xiaoli");
    }
}