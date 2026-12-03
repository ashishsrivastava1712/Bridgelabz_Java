/*
 * Program     : Automated Claim Fraud Assessment
 * Description : Evaluates insurance claims for preliminary fraud risk using a custom
 *               ClaimEvaluator functional interface, Predicate rules, BinaryOperator
 *               score aggregation, and Function.andThen() risk-band mapping.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public class ClaimFraudAssessment {

    // Static nested model representing an incoming insurance claim
    static class Claim {
        private final String claimId;
        private final String policyHolder;
        private final double claimAmount;
        private final double coverageLimit;
        private final int policyAgeDays;
        private final int priorClaimsLastYear;
        private final boolean supportingDocsAttached;

        Claim(
                String claimId,
                String policyHolder,
                double claimAmount,
                double coverageLimit,
                int policyAgeDays,
                int priorClaimsLastYear,
                boolean supportingDocsAttached) {
            this.claimId = claimId;
            this.policyHolder = policyHolder;
            this.claimAmount = claimAmount;
            this.coverageLimit = coverageLimit;
            this.policyAgeDays = policyAgeDays;
            this.priorClaimsLastYear = priorClaimsLastYear;
            this.supportingDocsAttached = supportingDocsAttached;
        }

        String getClaimId() {
            return claimId;
        }

        String getPolicyHolder() {
            return policyHolder;
        }

        double getClaimAmount() {
            return claimAmount;
        }

        double getCoverageLimit() {
            return coverageLimit;
        }

        int getPolicyAgeDays() {
            return policyAgeDays;
        }

        int getPriorClaimsLastYear() {
            return priorClaimsLastYear;
        }

        boolean hasSupportingDocs() {
            return supportingDocsAttached;
        }

        double getClaimToCoverageRatio() {
            return coverageLimit > 0 ? claimAmount / coverageLimit : 1.0;
        }
    }

    // Custom functional interface computing an integer fraud risk score (0-100) for a claim
    @FunctionalInterface
    interface ClaimEvaluator {
        int scoreRisk(Claim claim);
    }

    // Reads a single insurance claim interactively from the user
    private static Claim readClaimInput(Scanner scanner, int index) {
        System.out.println("\n--- Insurance Claim #" + index + " ---");
        System.out.print("Claim ID (e.g., CLM-501): ");
        String id = scanner.nextLine().trim();

        System.out.print("Policyholder Name: ");
        String holder = scanner.nextLine().trim();

        System.out.print("Claimed Amount (INR): ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Policy Coverage Limit (INR): ");
        double limit = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Days Elapsed Since Policy Purchase: ");
        int ageDays = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Number of Prior Claims in Past 12 Months: ");
        int priorClaims = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Are Complete Supporting Documents Attached? (true/false): ");
        boolean docs = Boolean.parseBoolean(scanner.nextLine().trim());

        return new Claim(id, holder, amount, limit, ageDays, priorClaims, docs);
    }

    // Builds the list of independent risk-scoring evaluators for modular assessment
    private static List<ClaimEvaluator> buildRiskRules() {
        List<ClaimEvaluator> rules = new ArrayList<>();

        // Rule 1: High claim-to-coverage ratio near the upper policy limit
        Predicate<Claim> nearLimitClaim = c -> c.getClaimToCoverageRatio() >= 0.85;
        rules.add(c -> nearLimitClaim.test(c) ? 30 : (c.getClaimToCoverageRatio() >= 0.60 ? 15 : 0));

        // Rule 2: Claim filed very soon after buying the policy
        Predicate<Claim> earlyClaim = c -> c.getPolicyAgeDays() < 30;
        rules.add(c -> earlyClaim.test(c) ? 25 : (c.getPolicyAgeDays() < 90 ? 10 : 0));

        // Rule 3: Frequent claim history in the trailing year
        Predicate<Claim> frequentClaimant = c -> c.getPriorClaimsLastYear() >= 3;
        rules.add(c -> frequentClaimant.test(c) ? 25 : (c.getPriorClaimsLastYear() == 2 ? 12 : 0));

        // Rule 4: Missing mandatory bills, receipts, or verification reports
        Predicate<Claim> missingDocuments = c -> !c.hasSupportingDocs();
        rules.add(c -> missingDocuments.test(c) ? 20 : 0);

        return rules;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Insurance Claim Fraud Assessment Engine ===");
        System.out.print("Enter number of claims to assess: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Claim> claims = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            claims.add(readClaimInput(scanner, i));
        }

        List<ClaimEvaluator> riskRules = buildRiskRules();

        // BinaryOperator caps combined risk score safely at 100
        BinaryOperator<Integer> cappedRiskAdder = (acc, next) -> Math.min(100, acc + next);

        // Function pipeline using andThen(): Claim -> Total Score -> Fraud Risk Verdict
        Function<Claim, Integer> totalScoreExtractor = claim -> {
            int aggregate = 0;
            for (ClaimEvaluator rule : riskRules) {
                aggregate = cappedRiskAdder.apply(aggregate, rule.scoreRisk(claim));
            }
            return aggregate;
        };

        Function<Integer, String> riskTierClassifier = score -> {
            if (score >= 70) {
                return "HIGH RISK -> Escalate to Special Investigation Unit (SIU)";
            } else if (score >= 40) {
                return "MEDIUM RISK -> Manual Adjuster Audit Required";
            }
            return "LOW RISK -> Eligible for Automated Fast-Track Settlement";
        };

        Function<Claim, String> fullAssessmentPipeline = totalScoreExtractor.andThen(riskTierClassifier);

        System.out.println("\n================ FRAUD ASSESSMENT RESULTS ================");
        int highRiskCount = 0;
        for (Claim claim : claims) {
            int score = totalScoreExtractor.apply(claim);
            String verdict = fullAssessmentPipeline.apply(claim);
            if (score >= 70) {
                highRiskCount++;
            }

            System.out.printf("[%s] %-16s | Claim: INR %10.2f | Risk Score: %3d/100%n",
                    claim.getClaimId(), claim.getPolicyHolder(), claim.getClaimAmount(), score);
            System.out.println("   Verdict: " + verdict);
        }

        System.out.println("----------------------------------------------------------");
        System.out.println("Total Claims Assessed: " + claims.size()
                + " | High-Risk Escalations: " + highRiskCount);
        System.out.println("==========================================================");

        scanner.close();
    }
}
