# 🧪 SSD Interactive Lab: Unit Testing, TDD & JUnit 5 Test Suite Design
**Software Systems Development (CRN 12391) · Level 5**  
**The British College (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████████████████] Step 3 of 3 (In Progress)
```

---

## 🎉 Step 2 Completed!
Outstanding! You utilized `@ParameterizedTest` with `@CsvSource` data tables to expose and resolve both calculation defects in the codebase.

---

## 🌿 Branching for Step 3

Create your feature branch for Step 3:

```bash
git checkout main
git pull origin main
git checkout -b feature/step3-edge-cases
```

---

## 📝 Step 3: Boundary Value Analysis & Code Coverage

Professional software testing is incomplete without testing **boundary conditions** and **invalid inputs**. What happens if negative numbers are passed to triangle side setters?

Open [`src/test/java/testing/Step3EdgeCasesAndCoverageTest.java`](src/test/java/testing/Step3EdgeCasesAndCoverageTest.java).

### Your Step 3 Tasks:

1. **Verify Negative Side Length Conversion:**
   * Test that negative values passed into constructors or `setSides()` are safely normalized using `Math.abs()`.
   * For example, `new Triangle(-10, 10, 10)` should produce side lengths `10, 10, 10` and classify as Equilateral.

2. **Verify Two-Side and One-Side Mutators:**
   * Test `setSides(int length, int other)`:
     * Sets `sideA` and `sideB` to `length`, and `sideC` to `other`.
     * Verify that `setSides(20, 30)` produces an Isosceles triangle.
   * Test `setSides(int length)`:
     * Sets all three sides to `length`.
     * Verify that `setSides(-15)` produces an Equilateral triangle with sides `15, 15, 15`.

3. **Run the Full Test Suite Locally:**
   ```bash
   mvn test
   ```
   All tests across:
   - `Step1TriangleClassificationTest`
   - `Step2ParameterizedCalculationsTest`
   - `Step3EdgeCasesAndCoverageTest`
   must pass!

4. **Commit, Merge & Push:**
   ```bash
   git add src/test/java/testing/Step3EdgeCasesAndCoverageTest.java
   git commit -m "test: add boundary value analysis and edge case coverage tests"
   git checkout main
   git merge feature/step3-edge-cases
   git push origin main
   ```
5. Check your GitHub Actions tab. When tests pass, you will receive your **Lab 5 Completion Badge**!
