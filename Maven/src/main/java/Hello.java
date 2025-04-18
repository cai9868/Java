import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/hello")
public class Hello extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //这个打印是显示在Tomcat的控制台上(服务器端)
        System.out.println("hello world");
        //把内容显示到页面上，把"hello world"作为http响应的body部分
        resp.getWriter().write("hello world");
    }
}
