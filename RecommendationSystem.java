import java.util.*;

public class RecommendationSystem {
    public static void main(String[] args) {
        // Sample Data: User -> (Item, Rating)
        Map<String, Map<String, Integer>> userData = new HashMap<>();
        
        userData.put("UserA", Map.of("Laptop", 5, "Phone", 3, "Tablet", 4));
        userData.put("UserB", Map.of("Laptop", 4, "Phone", 5, "Monitor", 5));
        
        System.out.println("Generating recommendations for UserA...");
        getRecommendations("UserA", userData);
    }

    public static void getRecommendations(String targetUser, Map<String, Map<String, Integer>> data) {
        Map<String, Integer> targetRatings = data.get(targetUser);
        
        for (String otherUser : data.keySet()) {
            if (otherUser.equals(targetUser)) continue;

            Map<String, Integer> otherRatings = data.get(otherUser);
            for (String item : otherRatings.keySet()) {
                // Recommend items the other user liked that the target user hasn't bought
                if (!targetRatings.containsKey(item) && otherRatings.get(item) >= 4) {
                    System.out.println("Recommended Item: " + item + " (Because " + otherUser + " liked it)");
                }
            }
        }
    }
}
