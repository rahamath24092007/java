
import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class EventQueue {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Login"),
            new Event("Logout")
        };

        Event[] result = growQueue(events, 4);

        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(result));
    }
}

