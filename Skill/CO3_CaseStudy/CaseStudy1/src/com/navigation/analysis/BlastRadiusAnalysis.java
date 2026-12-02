package com.navigation.analysis;

public class BlastRadiusAnalysis {

    public static void main(String[] args) {

        int affectedClasses = 6;
        int dependencyDepth = 3;
        int dependentModules = 4;
        int modificationEffort = 20;

        double score =
                (0.3 * affectedClasses)
                        + (0.2 * dependencyDepth)
                        + (0.2 * dependentModules)
                        + (0.3 * modificationEffort);

        System.out.println(
                "===== BLAST RADIUS ANALYSIS ====="
        );

        System.out.println(
                "Affected Classes: " + affectedClasses
        );

        System.out.println(
                "Dependency Depth: " + dependencyDepth
        );

        System.out.println(
                "Dependent Modules: " + dependentModules
        );

        System.out.println(
                "Modification Effort: "
                        + modificationEffort + " hours"
        );

        System.out.println(
                "Blast Radius Score: " + score
        );

        if (score >= 8) {
            System.out.println("Impact: HIGH");
        } else if (score >= 5) {
            System.out.println("Impact: MEDIUM");
        } else {
            System.out.println("Impact: LOW");
        }
    }
}