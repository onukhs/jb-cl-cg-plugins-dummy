package app.code_g_exmpl;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:14:29 PM
 * To change this template use File | Settings | File Templates.
 */
public class ChainExample {
    public void start() {
        step1();
    }

    public void step1() {
        step2();
    }

    public void step2() {
        step3();
    }

    public void step3() {
        step4();
    }

    public void step4() {
        end();
    }

    public void end() {
        System.out.println("End of chain");
    }
}
