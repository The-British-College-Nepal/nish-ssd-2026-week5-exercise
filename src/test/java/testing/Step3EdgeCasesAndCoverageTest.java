package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Step 3: Edge Cases, Negative Bounds & Mutation Verification.
 *
 * Verifies that:
 * 1. Constructors and setSides handle negative inputs safely with Math.abs.
 * 2. setSides(int length, int other) and setSides(int length) update sides and classification properly.
 * 3. Full suite and calculation behavior remain intact.
 *
 * @author mdixon (adapted by Sudan Pudasaini)
 */
@DisplayName("Step 3: Edge Cases, Negative Values & Full Suite Verification")
public class Step3EdgeCasesAndCoverageTest {

    @ParameterizedTest(name = "Negative inputs [{0}, {1}, {2}] -> expected [{3}, {4}, {5}]")
    @CsvSource({
            "-10, 10, 10, 10, 10, 10",
            "10, -10, 10, 10, 10, 10",
            "10, 10, -10, 10, 10, 10",
            "-20, -20, -20, 20, 20, 20"
    })
    @DisplayName("Negative constructor side lengths convert to positive sides and equilateral triangle")
    void testNegativeSideInputs(int a, int b, int c, int expectedA, int expectedB, int expectedC) {
        Triangle tri = new Triangle(a, b, c);

        assertEquals(expectedA, tri.getSideA(), "Side A must match abs(a)");
        assertEquals(expectedB, tri.getSideB(), "Side B must match abs(b)");
        assertEquals(expectedC, tri.getSideC(), "Side C must match abs(c)");
        assertTrue(tri.getSideA() > 0, "Side A must be strictly positive");
        assertTrue(tri.getSideB() > 0, "Side B must be strictly positive");
        assertTrue(tri.getSideC() > 0, "Side C must be strictly positive");
        assertTrue(tri.isEquilateral(), "Normalized [10,10,10] or [20,20,20] should be equilateral");
    }

    @Test
    @DisplayName("setSides(a, b, c) normalizes negative values using Math.abs")
    void testSetThreeSidesWithNegatives() {
        Triangle tri = new Triangle();
        tri.setSides(-4, -5, -6);

        assertEquals(4, tri.getSideA());
        assertEquals(5, tri.getSideB());
        assertEquals(6, tri.getSideC());
        assertTrue(tri.isScalene());
    }

    @Test
    @DisplayName("setSides(length, other) sets sideA and sideB to length, and sideC to other")
    void testSetTwoSides() {
        Triangle tri = new Triangle();
        tri.setSides(20, 30);

        assertEquals(20, tri.getSideA());
        assertEquals(20, tri.getSideB());
        assertEquals(30, tri.getSideC());
        assertTrue(tri.isIsosceles());
        assertFalse(tri.isEquilateral());
        assertFalse(tri.isScalene());
    }

    @Test
    @DisplayName("setSides(length, other) normalizes negative arguments")
    void testSetTwoSidesWithNegatives() {
        Triangle tri = new Triangle();
        tri.setSides(-20, -30);

        assertEquals(20, tri.getSideA());
        assertEquals(20, tri.getSideB());
        assertEquals(30, tri.getSideC());
        assertTrue(tri.isIsosceles());
    }

    @Test
    @DisplayName("setSides(length) sets all three sides to the given absolute length")
    void testSetOneSide() {
        Triangle tri = new Triangle();
        tri.setSides(-15);

        assertEquals(15, tri.getSideA());
        assertEquals(15, tri.getSideB());
        assertEquals(15, tri.getSideC());
        assertTrue(tri.isEquilateral());
        assertFalse(tri.isIsosceles());
        assertFalse(tri.isScalene());
    }
}