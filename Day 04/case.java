import java.util.*;

class case {

    static void rankPlayers(String players[], int scores[]) {

        Integer index[] = new Integer[players.length];

        for (int i = 0; i < players.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " - " + scores[i]);
        }
    }

    public static void main(String[] args) {

        String players[] = {"Ravi", "arun", "Kumar", "Bala"};
        int scores[] = {90, 95, 90, 95};

        rankPlayers(players, scores);
    }
}