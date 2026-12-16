package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
public class Assignment {
    @Getter
    private static int nextId = 1;
    private final String assignmentId;
    @Setter
    private String assignmentName;
    @Setter
    private double weight;
    private final List<Integer> scores = new ArrayList<>();

    public Assignment(String assignmentName, double weight) {
        assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.assignmentName = assignmentName;
        this.weight = weight;
    }

    /**
     * Ignores missing scores and returns zero if none are recorded.
     */
    public double calcAssignmentAvg() {
        int total = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                total += score;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return (double) total / count;
    }

    /**
     * Generates one score per student using the assigned score ranges.
     */
    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;
            if (number == 0) {
                score = random.nextInt(60);
            } else if (number <= 2) {
                score = 60 + random.nextInt(10);
            } else if (number <= 4) {
                score = 70 + random.nextInt(10);
            } else if (number <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }
            scores.set(i, score);
        }
    }

    public String toString() {
        return assignmentId + ", " + assignmentName + ", " + weight;
    }
}
