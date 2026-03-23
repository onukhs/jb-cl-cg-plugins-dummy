package app.code_g_exmpl;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:16:15 PM
 * To change this template use File | Settings | File Templates.
 */
public class DeepChain {
    public void m1() { m2(); }
    public void m2() { m3(); }
    public void m3() { m4(); }
    public void m4() { m5(); }
    public void m5() { m6(); }
    public void m6() { m7(); }
    public void m7() { m8(); }
    public void m8() { m9(); }
    public void m9() { m10(); }
    public void m10() { System.out.println("Deep chain end"); }
}
