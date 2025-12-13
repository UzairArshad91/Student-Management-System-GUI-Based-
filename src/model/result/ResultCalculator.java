// src/result/ResultCalculator.java
package src.model.result;

public interface ResultCalculator {
    double passMarks = 50.0;

    double calculateTotal();      // sum of marksObtained
    double calculatePercentage(); // average percentage
    String calculateGrade();      // overall letter grade based on percentage
}