/*
 * Program     : Multi-Stage Loan Underwriting and Approval Engine
 * Description : Evaluates FinTech loan applications across credit, debt-to-income, and
 *               pricing stages using custom functional interfaces, Predicate, BiPredicate,
 *               Function, BiFunction, UnaryOperator, composition, and Stream Collectors.
 * Author      : Ashish Srivastava
 * Date        : 22/10/2026
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class LoanUnderwritingEngine {

    // Base annual interest rate before credit-tier and tenure risk adjustments
    private static final double BASE_ANNUAL_RATE = 9.5;

    // Static nested model representing a submitted FinTech loan application
    static class LoanApplication {
        private final String applicationId;
        private final String applicantName;
        private final int creditScore;
        private final double monthlyIncome;
        private final double existingMonthlyDebt;
        private final double requestedAmount;
        private final int tenureMonths;
        private final int employmentYears;

        LoanApplication(
                String applicationId,
                String applicantName,
                int creditScore,
                double monthlyIncome,
                double existingMonthlyDebt,
                double requestedAmount,
                int tenureMonths,
                int employmentYears) {
            this.applicationId = applicationId;
            this.applicantName = applicantName;
            this.creditScore = creditScore;
            this.monthlyIncome = monthlyIncome;
            this.existingMonthlyDebt = existingMonthlyDebt;
            this.requestedAmount = requestedAmount;
            this.tenureMonths = tenureMonths;
            this.employmentYears = employmentYears;
        }

        String getApplicationId() {
            return applicationId;
        }

        String getApplicantName() {
            return applicantName;
        }

        int getCreditScore() {
            return creditScore;
        }

        double getMonthlyIncome() {
            return monthlyIncome;
        }

        double getExistingMonthlyDebt() {
            return existingMonthlyDebt;
        }

        double getRequestedAmount() {
            return requestedAmount;
        }

        int getTenureMonths() {
            return tenureMonths;
        }

        int getEmploymentYears() {
            return employmentYears;
        }

        double getDebtToIncomeRatio() {
            return monthlyIncome > 0 ? existingMonthlyDebt / monthlyIncome : 1.0;
        }
    }

    // Static nested model capturing the final underwriting verdict and loan terms
    static class LoanDecision {
        private final LoanApplication application;
        private final String status;
        private final String riskBand;
        private final double approvedAmount;
        private final double interestRatePercent;
        private final double monthlyEmi;
        private final String remarks;

        LoanDecision(
                LoanApplication application,
                String status,
                String riskBand,
                double approvedAmount,
                double interestRatePercent,
                double monthlyEmi,
                String remarks) {
            this.application = application;
            this.status = status;
            this.riskBand = riskBand;
            this.approvedAmount = approvedAmount;
            this.interestRatePercent = interestRatePercent;
            this.monthlyEmi = monthlyEmi;
            this.remarks = remarks;
        }

        LoanApplication getApplication() {
            return application;
        }

        String getStatus() {
            return status;
        }

        String getRiskBand() {
            return riskBand;
        }

        double getApprovedAmount() {
            return approvedAmount;
        }

        double getInterestRatePercent() {
            return interestRatePercent;
        }

        double getMonthlyEmi() {
            return monthlyEmi;
        }

        String getRemarks() {
            return remarks;
        }
    }

    // Custom functional interface representing an underwriting eligibility gate
    @FunctionalInterface
    interface LoanEligibility {
        boolean isEligible(LoanApplication application);
    }

    // Standard reducing-balance EMI formula for monthly loan repayments
    private static double calculateMonthlyEmi(double principal, double annualRatePercent, int months) {
        if (principal <= 0 || months <= 0) {
            return 0.0;
        }
        double monthlyRate = (annualRatePercent / 100.0) / 12.0;
        double growthFactor = Math.pow(1.0 + monthlyRate, months);
        return (principal * monthlyRate * growthFactor) / (growthFactor - 1.0);
    }

    // Reads one loan application interactively from console input
    private static LoanApplication readApplication(Scanner scanner, int index) {
        System.out.println("\n--- Loan Application #" + index + " ---");
        System.out.print("Application ID (e.g., LN-801): ");
        String id = scanner.nextLine().trim();

        System.out.print("Applicant Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Credit Score (300-900): ");
        int score = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Gross Monthly Income (INR): ");
        double income = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Existing Monthly Debt Obligations (INR): ");
        double debt = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Requested Loan Amount (INR): ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Loan Tenure (months): ");
        int tenure = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Years in Current Employment: ");
        int employmentYears = Integer.parseInt(scanner.nextLine().trim());

        return new LoanApplication(id, name, score, income, debt, amount, tenure, employmentYears);
    }

    // Prints individual decisions alongside Stream-grouped summary metrics
    private static void printUnderwritingReport(List<LoanDecision> decisions) {
        System.out.println("\n================ LOAN UNDERWRITING DECISIONS ================");
        for (LoanDecision d : decisions) {
            LoanApplication app = d.getApplication();
            System.out.printf("[%s] %-15s | Status: %-13s | Band: %-8s | Credit: %d | DTI: %4.1f%%%n",
                    app.getApplicationId(),
                    app.getApplicantName(),
                    d.getStatus(),
                    d.getRiskBand(),
                    app.getCreditScore(),
                    app.getDebtToIncomeRatio() * 100.0);

            if (!d.getStatus().equals("REJECTED")) {
                System.out.printf("   Sanctioned: INR %.2f @ %.2f%% p.a. | Monthly EMI: INR %.2f%n",
                        d.getApprovedAmount(), d.getInterestRatePercent(), d.getMonthlyEmi());
            }
            System.out.println("   Remarks   : " + d.getRemarks());
        }

        // Group decisions by status using Stream Collectors
        Map<String, Long> statusBreakdown = decisions.stream()
                .collect(Collectors.groupingBy(LoanDecision::getStatus, Collectors.counting()));

        double totalSanctioned = decisions.stream()
                .mapToDouble(LoanDecision::getApprovedAmount)
                .sum();

        System.out.println("-------------------------------------------------------------");
        System.out.println("Status Summary          : " + statusBreakdown);
        System.out.printf("Total Sanctioned Volume : INR %.2f%n", totalSanctioned);
        System.out.println("=============================================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Multi-Stage FinTech Loan Underwriting Engine ===");
        System.out.print("Enter number of loan applications to process: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<LoanApplication> applications = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            applications.add(readApplication(scanner, i));
        }

        // Stage 1: Core screening Predicates and BiPredicate
        Predicate<LoanApplication> minimumCreditCheck = app -> app.getCreditScore() >= 650;
        Predicate<LoanApplication> employmentStabilityCheck = app -> app.getEmploymentYears() >= 1;
        BiPredicate<LoanApplication, Double> dtiThresholdCheck =
                (app, maxDti) -> app.getDebtToIncomeRatio() <= maxDti;

        // Custom functional interface combining Stage 1 eligibility gates
        LoanEligibility primaryGate = app ->
                minimumCreditCheck.test(app)
                        && employmentStabilityCheck.test(app)
                        && dtiThresholdCheck.test(app, 0.45);

        // Stage 2: Function classifying risk band from applicant credit score
        Function<LoanApplication, String> riskBandClassifier = app -> {
            if (app.getCreditScore() >= 780) {
                return "PRIME";
            } else if (app.getCreditScore() >= 710) {
                return "STANDARD";
            }
            return "SUBPRIME";
        };

        // Stage 3: BiFunction determining raw interest rate by risk band and tenure
        BiFunction<String, Integer, Double> baseRateCalculator = (band, tenure) -> {
            double rate = BASE_ANNUAL_RATE;
            if (band.equals("PRIME")) {
                rate -= 1.25;
            } else if (band.equals("SUBPRIME")) {
                rate += 2.75;
            }
            if (tenure > 60) {
                rate += 0.50;
            }
            return rate;
        };

        // Composed UnaryOperators capping rates within regulatory bounds and rounding cleanly
        UnaryOperator<Double> applyRegulatoryCap = rate -> Math.max(7.5, Math.min(18.0, rate));
        UnaryOperator<Double> roundTwoDecimals = rate -> Math.round(rate * 100.0) / 100.0;
        Function<Double, Double> finalRateNormalizer = applyRegulatoryCap.andThen(roundTwoDecimals);

        // Stage 4: Evaluate each application through the multi-stage pipeline using Stream API
        List<LoanDecision> decisions = applications.stream().map(app -> {
            String band = riskBandClassifier.apply(app);

            if (!primaryGate.isEligible(app)) {
                String reason = !minimumCreditCheck.test(app)
                        ? "Credit score below minimum threshold (650)"
                        : (!employmentStabilityCheck.test(app)
                        ? "Less than 1 year continuous employment"
                        : "Existing debt-to-income ratio exceeds 45%");
                return new LoanDecision(app, "REJECTED", band, 0.0, 0.0, 0.0, reason);
            }

            double finalRate = finalRateNormalizer.apply(baseRateCalculator.apply(band, app.getTenureMonths()));

            // Limit sanctioned principal to 18x gross monthly income for prudential lending
            double maxPrudentialAmount = app.getMonthlyIncome() * 18.0;
            double sanctionedAmount = Math.min(app.getRequestedAmount(), maxPrudentialAmount);
            double emi = calculateMonthlyEmi(sanctionedAmount, finalRate, app.getTenureMonths());

            // Check whether combined EMI + existing debt stays within 55% of monthly income
            boolean affordable = (emi + app.getExistingMonthlyDebt()) <= (app.getMonthlyIncome() * 0.55);
            if (!affordable) {
                return new LoanDecision(
                        app, "MANUAL REVIEW", band, sanctionedAmount, finalRate, emi,
                        "Projected EMI pushes total monthly obligations past 55% of income");
            }

            String remark = sanctionedAmount < app.getRequestedAmount()
                    ? "Approved with prudential cap applied (18x monthly income)"
                    : "Fully approved for requested principal";
            return new LoanDecision(app, "APPROVED", band, sanctionedAmount, finalRate, emi, remark);
        }).collect(Collectors.toList());

        printUnderwritingReport(decisions);
        scanner.close();
    }
}
