// src/result/ResultCalculator.java
package src.model.result;

public interface ResultCalculator {
    static final double PASS_MARKS = 50.0;

    void calculateTotal();      // sum of marksObtained
    void calculatePercentage(); // average percentage
    void calculateGrade();      // overall letter grade based on percentage
}