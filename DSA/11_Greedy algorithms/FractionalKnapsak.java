import java.util.Arrays;
import java.util.Comparator;

class FractionalKnapsack {
    // Function to get the maximum value
    private static double getMaxValue(ItemValue[] arr, int capacity) {
        // 1. Sorting items in decreasing order by profit/weight ratio
        Arrays.sort(arr, new Comparator<ItemValue>() { // using comparator interface for sorting
            @Override // overriding the compare method
            public int compare(ItemValue item1, ItemValue item2) {
                double cpr1 = (double) item1.profit / item1.weight;
                double cpr2 = (double) item2.profit / item2.weight;

                if (cpr1 < cpr2)
                    return 1;
                else
                    return -1;
            }
        });

        double totalValue = 0;

        for (ItemValue i : arr) {
            int curWt = i.weight;
            int curProfit = i.profit;

            if (capacity - curWt >= 0) {
                // This weight can be picked whole
                capacity = capacity - curWt;
                totalValue += curProfit;
            } else {
                // Item can't be picked whole
                double fraction = ((double) capacity / (double) curWt);
                totalValue += (curProfit * fraction);
                capacity = (int) (capacity - (curWt * fraction));
                break;
            }
        }

        return totalValue;
    }

    // ItemValue class to store profit and weight
    static class ItemValue {
        int profit, weight;

        // ItemValue constructor
        public ItemValue(int profit, int weight) {
            this.weight = weight;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        ItemValue[] arr = { new ItemValue(25, 5), new ItemValue(75, 10), new ItemValue(100, 12),
                            new ItemValue(50, 4), new ItemValue(45, 7), new ItemValue(90, 9), new ItemValue(30, 3) };

        int capacity = 37;

        // Function call
        double maxValue = getMaxValue(arr, capacity);
        System.out.println("Maximum profit is: " + maxValue);
    }
}
