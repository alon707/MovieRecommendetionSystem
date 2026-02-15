import java.io.IOException;
import java.util.List;
import java.util.Scanner;

    public static void main(String[] args) {
        RecommendationEngine engine = new RecommendationEngine();
        Scanner scanner = new Scanner(System.in);

        try {
            engine.loadData("movies.csv");
            System.out.println("Movies loaded successfully!");
        } catch (IOException e) {
            System.err.println("Error loading movies file: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n--- Movie Recommendation System ---");
            System.out.println("1. Recommend by existing movie");
            System.out.println("2. Recommend by preferences");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.next();

            if (choice.equals("1")) {
                System.out.println("\nSelect a movie from the list:");
                for (int i = 0; i < engine.movies.size(); i++) {
                    System.out.println(i + ". " + engine.movies.get(i).getTitle());
                }

                System.out.print("Enter movie index: ");
                int index = scanner.nextInt();
                Movie selectedMovie = engine.getMovieByIndex(index);

                if (selectedMovie != null) {
                    System.out.println("Finding matches for: " + selectedMovie.getTitle());
                    List<String> recommendations = engine.getRecommendations(selectedMovie.getAttributes(), 3);
                    System.out.println("Top 3 Recommendations: " + recommendations);
                } else {
                    System.out.println("Invalid index.");
                }

            } else if (choice.equals("2")) {
                double[] userPrefs = new double[engine.weights.length];
                System.out.println("\nRate your preferences (0-5):");

                for (int i = 0; i < engine.featureNames.length; i++) {
                    System.out.print("Rate " + engine.featureNames[i] + ": ");
                    double val = scanner.nextDouble();
                    userPrefs[i] = val / 5.0;
                }

                List<String> recommendations = engine.getRecommendations(userPrefs, 3);
                System.out.println("Top 3 Recommendations based on your taste: " + recommendations);

            } else if (choice.equals("3")) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid option, try again.");
            }
        }
        scanner.close();
    }
