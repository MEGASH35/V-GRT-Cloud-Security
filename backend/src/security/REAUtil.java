package security;

import java.util.Random;

public class REAUtil {

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final Random RANDOM = new Random();

    /**
     * Generates a random encryption/access key.
     *
     * @param length Length of the key
     * @return Random key
     */
    public static String generateRandomKey(int length) {

        StringBuilder key = new StringBuilder();

        for (int i = 0; i < length; i++) {
            key.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }

        return key.toString();
    }

    /**
     * Simulates Risk Evaluation Analysis (REA).
     *
     * @param riskScore Value between 0 and 100
     * @return Risk Level
     */
    public static String evaluateRisk(int riskScore) {

        if (riskScore < 30) {
            return "LOW";
        }

        if (riskScore < 70) {
            return "MEDIUM";
        }

        return "HIGH";
    }

    /**
     * Checks whether access should be granted.
     */
    public static boolean allowAccess(int riskScore) {
        return riskScore < 70;
    }

    /**
     * Prints REA report.
     */
    public static void printReport(int riskScore) {

        System.out.println("========== REA REPORT ==========");
        System.out.println("Risk Score : " + riskScore);
        System.out.println("Risk Level : " + evaluateRisk(riskScore));
        System.out.println("Access     : "
                + (allowAccess(riskScore) ? "GRANTED" : "DENIED"));
        System.out.println("================================");
    }
}