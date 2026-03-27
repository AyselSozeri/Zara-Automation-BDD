package utils;

import com.aventstack.extentreports.ExtentTest;

//Her senaryonun extent testini TL de tutar
public class ExtentTestManager {
    private static final ThreadLocal<ExtentTest> TL = new ThreadLocal<>();

    public static void set(ExtentTest test) {
        TL.set(test);
    }
    public static ExtentTest get() {
        return TL.get();
    }
    public static void remove() {
        TL.remove();
    }
}
