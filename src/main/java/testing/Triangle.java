package testing;

/**
 * A Triangle defined by three integer side lengths.
 *
 * NOTE: This class contains subtle algorithmic and arithmetic bugs
 * intentionally planted from the original LBU syllabus exercise!
 *
 * Your mission across the lab steps is to:
 * 1. Build an exhaustive JUnit 5 test suite covering Equilateral, Isosceles, Scalene, and copy.
 * 2. Write Parameterized tests for perimeter and average calculations that unmask the bugs.
 * 3. Fix the bugs in this class until all tests pass with 100% test coverage.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Triangle {

    private int sideA;
    private int sideB;
    private int sideC;

    /**
     * An Isosceles triangle is a triangle which has exactly two equal length sides.
     *
     * @return true if the triangle is isosceles
     */
    public boolean isIsosceles() {
        return (sideA == sideB && sideA != sideC)
                || (sideB == sideC && sideB != sideA)
                || (sideC == sideA && sideC != sideB);
    }

    /**
     * An Equilateral triangle is a triangle which has all three equal length sides.
     *
     * @return true if the triangle is equilateral
     */
    public boolean isEquilateral() {
        return (sideA == sideB && sideA == sideC);
    }

    /**
     * A scalene triangle is a triangle in which all three sides are of different lengths.
     *
     * @return true if the triangle is scalene
     */
    public boolean isScalene() {
        return (sideA != sideB && sideA != sideC && sideB != sideC);
    }

    /**
     * Sets each side of the triangle to a given value.
     *
     * @param a length of side A
     * @param b length of side B
     * @param c length of side C
     */
    public void setSides(int a, int b, int c) {
        sideA = Math.abs(a);
        sideB = Math.abs(b);
        sideC = Math.abs(c);
    }

    /**
     * Sets the triangle to be equilateral with all sides set to the given length.
     *
     * @param length the length of side A, B and C
     */
    public void setSides(int length) {
        sideA = sideB = sideC = Math.abs(length);
    }

    /**
     * Sets the triangle with sideA and sideB equal to length, and sideC equal to other.
     *
     * @param length the length of side A and B
     * @param other the length of side C
     */
    public void setSides(int length, int other) {
        sideA = sideB = Math.abs(length);
        sideC = Math.abs(other);
    }

    /**
     * Creates and returns a copy of the triangle. Changing the side lengths
     * of the copy will not affect the original triangle.
     *
     * @return a copy of the Triangle
     */
    public Triangle copy() {
        return new Triangle(sideA, sideB, sideC);
    }

    /**
     * Calculates the total perimeter of all the sides.
     *
     * @return the total perimeter of all the sides.
     */
    public int getPerimeter() {
        return sideA + sideB + sideC;
    }

    /**
     * Calculates the average length of the sides.
     *
     * @return the average length of the sides as an integer.
     */
    public int getAverageLength() {
        return (sideA + sideB + sideC) / 3;
    }

    /**
     * Gets length of Side A
     * @return sideA
     */
    public int getSideA() {
        return sideA;
    }

    /**
     * Gets length of Side B
     * @return sideB
     */
    public int getSideB() {
        return sideB;
    }

    /**
     * Gets length of Side C
     * @return sideC
     */
    public int getSideC() {
        return sideC;
    }

    // --- Constructors ---

    /**
     * Creates a triangle with each side set to a given value.
     *
     * @param a length of side A
     * @param b length of side B
     * @param c length of side C
     */
    public Triangle(int a, int b, int c) {
        sideA = Math.abs(a);
        sideB = Math.abs(b);
        sideC = Math.abs(c);
    }

    /**
     * Creates an equilateral triangle with all sides set to the given length.
     *
     * @param length the length of side A, B and C
     */
    public Triangle(int length) {
        sideA = sideB = sideC = Math.abs(length);
    }

    /**
     * Creates an equilateral triangle with all sides set to 1.
     */
    public Triangle() {
        sideA = sideB = sideC = 1;
    }
}