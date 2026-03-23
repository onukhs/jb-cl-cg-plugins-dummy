package app.code_g_exmpl;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:15:17 PM
 * To change this template use File | Settings | File Templates.
 */
public class ChainWithCycle {


    public void start() {
        a();
    }

    public void a() {
        b();
    }

    public void b() {
        c();
    }

    public void c() {
        a();
    }
}

