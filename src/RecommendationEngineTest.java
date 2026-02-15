import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RecommendationEngineTest {

    @Test
    public void testIdenticalVectors() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0, 3.0};
        double[] weights = {1.0, 1.0, 1.0};

        double result = RecommendationEngine.calculateSimilarity(v1, v2, weights);
        Assertions.assertEquals(1.0, result, 0.0001, "Identical vectors should have similarity of 1.0");
    }

    @Test
    public void testOrthogonalVectors() {
        double[] v1 = {1.0, 0.0};
        double[] v2 = {0.0, 1.0};
        double[] weights = {1.0, 1.0};

        double result = RecommendationEngine.calculateSimilarity(v1, v2, weights);
        Assertions.assertEquals(0.0, result, 0.0001, "Orthogonal vectors should have similarity of 0.0");
    }

    @Test
    public void testWeightedSimilarity() {
        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};
        double[] weights = {0.5, 0.5};

        double result = RecommendationEngine.calculateSimilarity(v1, v2, weights);
        Assertions.assertEquals(0.7071, result, 0.001, "Weighted calculation mismatch");
    }

    @Test
    public void testLengthMismatch() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0};
        double[] weights = {1.0, 1.0, 1.0};

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            RecommendationEngine.calculateSimilarity(v1, v2, weights);
        }, "Should throw IllegalArgumentException for mismatched lengths");
    }
}