package testNG_SamplePgms;

import org.testng.annotations.Test;

public class groupingTestNGEg {
    @Test(groups = "Regression")
    public static void testONE() {
        System.out.println("This is test one");
    }

    @Test(groups = "Regression")
    public static void testTWO() {
        System.out.println("This is test two");
    }

    @Test(groups = "sanity")
    public static void testTHREE() {
        System.out.println("This is test three");
    }
    @Test(groups = {"sanity","smoke"})
    public static void testFOUR() {
        System.out.println("This is test four");
    }
    @Test(groups = "smoke")
    public static void testFIVE() {
        System.out.println("This is test five");
    }
}
