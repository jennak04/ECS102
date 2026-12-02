public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor(){
        currentPrice = 0.0;
        tickChange = 0.0;
        highestPrice = 0.0;
        lowestPrice = 0.0;
        totalTicks = 0;
        priceSum = 0.0;
    }

    public void processTick(double price){
        if(totalTicks==0){
            tickChange = 0.0;
        } else{
            tickChange=price-currentPrice;
        }
        currentPrice = price;
        totalTicks++;
        priceSum += price;

        if (price > highestPrice){
            highestPrice = price;
        }

        if (price <lowestPrice){
            lowestPrice = price;
        }
    }

    public double getAveragePrice(){
        return priceSum/totalTicks;
    }

    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}