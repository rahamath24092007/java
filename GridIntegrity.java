
import java.util.Arrays;

public class GridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Rahamath", 20, new Object[]{10, 20}}
        };

        Object[][] b = {
            {"Rahamath", 20, new Object[]{10, 20}}
        };

        System.out.println("Sheets Equal: " + areSheetsEqual(a, b));

        System.out.println("Digest A: " + sheetDigest(a));

        System.out.println("Digest B: " + sheetDigest(b));

        System.out.println("Digests Equal: " +
                (sheetDigest(a) == sheetDigest(b)));
    }
}

