public class profitlosscalculator {
    public static void main(String[] args) {
        double costPrice = 129.0;
        double sellingPrice = 191.0;

        if (sellingPrice >= costPrice) {
            double profit = sellingPrice - costPrice;
            double profitPercentage = (profit / costPrice) * 100.0;
            
            // Using a single print statement for multiline output with variables
            System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice + "\n" +
                               "The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage + "%");
        } else {
            double loss = costPrice - sellingPrice;
            double lossPercentage = (loss / costPrice) * 100.0;

            System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice + "\n" +
                               "The Loss is INR " + loss + " and the Loss Percentage is " + lossPercentage + "%");
        }
    }
}