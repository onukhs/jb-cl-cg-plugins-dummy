package app.code_g_exmpl;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 9:15:51 PM
 * To change this template use File | Settings | File Templates.
 */
public class DirectRecursion {

    public int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public void infiniteLoop() {
        infiniteLoop();
    }
}
