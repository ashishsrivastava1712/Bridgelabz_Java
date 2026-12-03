/*
 * Program     : Profit And Loss
 * Description : Implements Profit And Loss as part of JavaProgrammingElements practice exercises.
 *               The program processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 23/09/2026
 */
// Defines ProfitAndLoss class logic and operations
class ProfitAndLoss {
    // Entry point of the program
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;
        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice);
        System.out.println("The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}
