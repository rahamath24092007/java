
import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static void resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Worker", "Admin"};

        resetShiftRoster(roster, "OPEN");

        List<String> list = Arrays.asList(roster);

        System.out.println("Reset Roster:");
        System.out.println(list);

        list.set(1, "Supervisor");

        System.out.println("After Modification:");
        System.out.println(Arrays.toString(roster));

        try {
            list.add("New Worker");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed");
        }
    }
}

