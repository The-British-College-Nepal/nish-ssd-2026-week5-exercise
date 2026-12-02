
package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Step 1: Triangle Classification & Construction Tests")
public class Step1TriangleClassificationTest {

    // Checks that the default constructor creates a triangle with sides 1, 1, 1.
    @Test
    @DisplayName("Default constructor creates an equilateral triangle")
    void testDefaultConstructor() {

        Triangle tri = new Triangle();

        assertTrue(tri.isEquilateral());
        assertFalse(tri.isScalene());
        assertFalse(tri.isIsosceles());

        assertEquals(1, tri.getSideA());
        assertEquals(1, tri.getSideB());
        assertEquals(1, tri.getSideC());
    }

    // Checks that a single length is assigned to all three sides.
    @Test
    @DisplayName("Single-length constructor creates an equilateral triangle")
    void testSingleLengthConstructor() {

        Triangle tri = new Triangle(10);

        assertTrue(tri.isEquilateral());
        assertFalse(tri.isScalene());
        assertFalse(tri.isIsosceles());

        assertEquals(10, tri.getSideA());
        assertEquals(10, tri.getSideB());
        assertEquals(10, tri.getSideC());
    }

    // Checks whether the three-argument constructor classifies each triangle correctly.
    @Test
    @DisplayName("Three-argument constructor correctly classifies triangles")
    void testThreeArgumentConstructor() {

        // All three sides are equal.
        Triangle triEqui = new Triangle(10, 10, 10);

        assertTrue(triEqui.isEquilateral());
        assertFalse(triEqui.isScalene());
        assertFalse(triEqui.isIsosceles());

        // Only two sides are equal.
        Triangle triIso = new Triangle(10, 10, 20);

        assertFalse(triIso.isEquilateral());
        assertFalse(triIso.isScalene());
        assertTrue(triIso.isIsosceles());

        // All three sides are different.
        Triangle triScalene = new Triangle(10, 20, 30);

        assertFalse(triScalene.isEquilateral());
        assertTrue(triScalene.isScalene());
        assertFalse(triScalene.isIsosceles());
    }

    // Checks that changing the order of the sides does not affect scalene classification.
    @Test
    @DisplayName("isScalene handles different side orders")
    void testIsScalenePermutations() {

        Triangle tri1 = new Triangle(1, 2, 3);
        assertTrue(tri1.isScalene());

        Triangle tri2 = new Triangle(3, 2, 1);
        assertTrue(tri2.isScalene());

        Triangle tri3 = new Triangle(2, 3, 1);
        assertTrue(tri3.isScalene());
    }

    // Checks all three possible combinations of two equal sides.
    @Test
    @DisplayName("isIsosceles handles different pairs of equal sides")
    void testIsIsoscelesPermutations() {

        // Side A and B are equal.
        Triangle triAB = new Triangle(10, 10, 20);
        assertTrue(triAB.isIsosceles());

        // Side B and C are equal.
        Triangle triBC = new Triangle(20, 10, 10);
        assertTrue(triBC.isIsosceles());

        // Side A and C are equal.
        Triangle triAC = new Triangle(10, 20, 10);
        assertTrue(triAC.isIsosceles());
    }

    // Checks that changing a copied triangle does not change the original.
    @Test
    @DisplayName("copy() creates an independent copy")
    void testCopyIndependence() {

        Triangle original = new Triangle(5, 5, 5);

        // Create a copy of the original triangle.
        Triangle cloned = original.copy();

        // Change the sides of the copied triangle.
        cloned.setSides(10, 20, 30);

        // Check that the original triangle still has its original sides.
        assertEquals(5, original.getSideA());
        assertEquals(5, original.getSideB());
        assertEquals(5, original.getSideC());

        assertTrue(original.isEquilateral());
        assertFalse(original.isScalene());

        // Check that the copied triangle has the new side lengths.
        assertEquals(10, cloned.getSideA());
        assertEquals(20, cloned.getSideB());
        assertEquals(30, cloned.getSideC());

        assertTrue(cloned.isScalene());
        assertFalse(cloned.isEquilateral());
    }
}
