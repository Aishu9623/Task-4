import java.util.*;

public class Task4_RecommendationSystem {
    public static void main(String[] args) {
        // Subtask 1: User preferences dataset
        Map<String, List<String>> userPreferences = new HashMap<>();
        userPreferences.put("User1", Arrays.asList("BookA", "BookB"));
        userPreferences.put("User2", Arrays.asList("BookB", "BookC"));
        userPreferences.put("User3", Arrays.asList("BookC", "BookD"));
        userPreferences.put("User4", Arrays.asList("BookA", "BookD"));

        // Subtask 2: Generate recommendations based on common interests
        String targetUser = "User1";
        Set<String> recommendations = new HashSet<>();
        for (Map.Entry<String, List<String>> entry : userPreferences.entrySet()) {
            if (!entry.getKey().equals(targetUser)) {
                // If overlap found, add new recommendations
                for (String item : entry.getValue()) {
                    if (userPreferences.get(targetUser).contains(item)) {
                        recommendations.addAll(entry.getValue());
                    }
                }
            }
        }
        recommendations.removeAll(userPreferences.get(targetUser));
        System.out.println("Recommendations for " + targetUser + ": " + recommendations);
    }
}
