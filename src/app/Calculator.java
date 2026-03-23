package app;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 3:34:23 PM
 * To change this template use File | Settings | File Templates.
 */
public class Calculator {

    private int memory = 0;

    public static int add(int a, int b) {
        return a + b;
    }

    //test comment
    public static int subtraction(int a, int b) {
        
        return a-b;
    }
    //test comment
    public void saveToMemory(int value) {
        memory = value;
    }

        public int getMemory() {
        return memory;
    }

    public double add(double a, double b) {
        return a + b;
    }
}