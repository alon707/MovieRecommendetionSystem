import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class RecommendationEngine {

    public List<Movie> movies = new ArrayList<>();
    public double[] weights;
    public String[] featureNames;


    public void loadData(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            if (line != null) {
                String[] parts = line.split(",");
                featureNames = Arrays.copyOfRange(parts, 1, parts.length);
            }

            line = br.readLine();
            if (line != null) {
                String[] parts = line.split(",");
                weights = new double[parts.length - 1]; // דילוג על המילה Weights
                for (int i = 1; i < parts.length; i++) {
                    weights[i - 1] = Double.parseDouble(parts[i]);
                }
            }

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String title = parts[0];
                double[] attrs = new double[parts.length - 1];
                for (int i = 1; i < parts.length; i++) {
                    attrs[i - 1] = Double.parseDouble(parts[i]);
                }
                movies.add(new Movie(title, attrs));
            }
        }
    }


    public static double calculateSimilarity(double[] v1, double[] v2, double[] weights) {
        if (v1 == null || v2 == null || weights == null) {
            throw new IllegalArgumentException("Vectors cannot be null");
        }
        if (v1.length != v2.length || v1.length != weights.length) {
            throw new IllegalArgumentException("Vectors length mismatch");
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for (int i = 0; i < v1.length; i++) {
            dotProduct += weights[i] * v1[i] * v2[i];
            normA += weights[i] * Math.pow(v1[i], 2);
            normB += weights[i] * Math.pow(v2[i], 2);
        }

        if (normA == 0 || normB == 0) {
            return 0.0;
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public List<String> getRecommendations(double[] targetAttributes, int limit) {
        Map<String, Double> scores = new HashMap<>();

        for (Movie movie : movies) {

            double sim = calculateSimilarity(targetAttributes, movie.getAttributes(), weights);


            if (sim < 0.9999) {
                scores.put(movie.getTitle(), sim);
            }
        }

        return scores.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public Movie getMovieByIndex(int index) {
        if (index >= 0 && index < movies.size()) {
            return movies.get(index);
        }
        return null;
    }
}