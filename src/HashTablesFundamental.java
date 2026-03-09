import java.util.*;

public class HashTablesFundamental {

    // HashMap for username -> userId
    static HashMap<String, Integer> users = new HashMap<>();

    // HashMap for username attempt frequency
    static HashMap<String, Integer> attempts = new HashMap<>();


    // Check username availability
    public static boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }


    // Register user
    public static void registerUser(String username, int userId) {

        users.put(username, userId);
    }


    // Suggest alternatives
    public static List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        suggestions.add(username + "1");
        suggestions.add(username + "2");
        suggestions.add(username + "3");

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }


    // Find most attempted username
    public static String getMostAttempted() {

        String maxUser = "";
        int max = 0;

        for (String user : attempts.keySet()) {

            if (attempts.get(user) > max) {
                max = attempts.get(user);
                maxUser = user;
            }

        }

        return maxUser + " (" + max + " attempts)";
    }



    // MAIN METHOD
    public static void main(String[] args) {

        registerUser("john_doe", 101);

        System.out.println("Check john_doe: " + checkAvailability("john_doe"));
        System.out.println("Check jane_smith: " + checkAvailability("jane_smith"));

        System.out.println("Suggestions for john_doe: " + suggestAlternatives("john_doe"));

        System.out.println("Most attempted username: " + getMostAttempted());
    }
}