# 🧪 SSD Interactive Lab: Unit Testing, TDD & JUnit 5 Test Suite Design
**Software Systems Development (CRN 12391) · Level 5**  
**The British College (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [████████████░░░░░░] Step 2 of 3 (In Progress)
```

---

## 🎉 Step 1 Completed!
Great job! Your baseline constructor and classification tests are passing with full branch coverage.

---

## 🌿 Branching for Step 2

Create your feature branch for Step 2:

```bash
git checkout main
git pull origin main
git checkout -b feature/step2-bug-hunting
```

---

## 📝 Step 2: Parameterized Tests & Bug Hunting

Writing separate test methods for every numerical combination leads to bloated test suites. Modern JUnit 5 provides **Parameterized Tests** using `@ParameterizedTest` and `@CsvSource` to run a single test method across dozens of test fixtures.

Open [`src/test/java/testing/Step2ParameterizedCalculationsTest.java`](src/test/java/testing/Step2ParameterizedCalculationsTest.java).

### Your Step 2 Tasks:

1. **Run the Parameterized Tests against the existing code:**
   ```bash
   mvn test -Dtest=Step2ParameterizedCalculationsTest
   ```
   🚨 **Notice that tests FAIL!** The automated tests have uncovered two critical bugs in the legacy `Triangle.java` code.

2. **Diagnose and Fix Bug #1 (`getPerimeter()`):**
   * Open [`src/main/java/testing/Triangle.java`](src/main/java/testing/Triangle.java).
   * Look closely at `getPerimeter()`:
     ```java
     public int getPerimeter() {
         return sideA + sideB + sideB; // 🚨 BUG! Adds sideB twice!
     }
     ```
   * Fix it to properly add all three distinct sides:
     ```java
     return sideA + sideB + sideC;
     ```

3. **Diagnose and Fix Bug #2 (`getAverageLength()`):**
   * Look closely at `getAverageLength()`:
     ```java
     public int getAverageLength() {
         return sideA + sideB + sideC / 3; // 🚨 BUG! Precedence divides sideC first!
     }
     ```
   * Fix the arithmetic precedence:
     ```java
     return (sideA + sideB + sideC) / 3;
     ```

4. **Verify both test suites locally:**
   ```bash
   mvn test -Dtest=Step1TriangleClassificationTest,Step2ParameterizedCalculationsTest
   ```
   Both test classes must now report `BUILD SUCCESS`!

5. **Commit, Merge & Push:**
   ```bash
   git add src/main/java/testing/Triangle.java
   git commit -m "fix: resolve perimeter calculation and average precedence bugs"
   git checkout main
   git merge feature/step2-bug-hunting
   git push origin main
   ```
6. Check GitHub Actions! Pull `main` when tests pass to unlock **Step 3**.
