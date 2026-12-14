
import java.util.Arrays;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (a, b) -> {

            int result = Integer.compare(scores[b], scores[a]);

            if (result == 0) {
                return players[a].compareToIgnoreCase(players[b]);
            }

            return result;
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"John", "alice", "Bob"};
        int[] scores = {90, 95, 90};

        rankPlayers(players, scores);

        System.out.println("Ranked Players:");
        System.out.println(Arrays.toString(players));

        System.out.println("Scores:");
        System.out.println(Arrays.toString(scores));
    }
}

