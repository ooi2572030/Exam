package tool;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.action")
public class FrontController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            // 例: /main/Menu.action → main/Menu.action
            String path = req.getServletPath().substring(1);

            // main/Menu.action → main.MenuAction
            String name = path.replace(".a", "A").replace('/', '.');

            // ★ Actionクラスの完全修飾名を作る
            // scoremanager.main.MenuAction
            String className = "scoremanager." + name;

            // Action生成
            Action action = (Action) Class.forName(className)
                    .getDeclaredConstructor()
                    .newInstance();

            // 実行
            action.execute(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doGet(req, res);
        }
}