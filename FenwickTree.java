public class FenwickTree {

    int[] bit;
    int n;

    FenwickTree(int n) {
        this.n = n;
        bit = new int[n + 1];
    }

    // Point update: add val to index i
    void update(int i, int val) {
        for (; i <= n; i += (i & -i))
            bit[i] += val;
    }

    // Prefix sum query: sum of [1..i]
    int query(int i) {
        int sum = 0;
        for (; i > 0; i -= (i & -i))
            sum += bit[i];
        return sum;
    }

    // Range sum query: sum of [l..r]
    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }

    public static void main(String[] args) {

        System.out.println("FENWICK TREE -- HDFC Daily Spend Prefix Sums");
        System.out.println("============================================");

        // spend[1..15]; index 0 unused
        int[] spend = {0, 1200, 800, 0, 2400, 1500, 600, 0, 0, 3500, 0, 1100, 950, 700, 0, 0};

        System.out.println("Input spend[1..15] (January, Rs.):");
        String[] months = {"","Jan01","Jan02","Jan03","Jan04","Jan05",
                           "Jan06","Jan07","Jan08","Jan09","Jan10",
                           "Jan11","Jan12","Jan13","Jan14","Jan15"};
        for (int i = 1; i <= 15; i++) {
            System.out.printf("%-6s:%-5d", months[i], spend[i]);
            if (i % 5 == 0) System.out.println();
        }

        FenwickTree ft = new FenwickTree(15);
        for (int i = 1; i <= 15; i++) ft.update(i, spend[i]);

        System.out.println("\nBIT Array bit[1..15]:");
        for (int i = 1; i <= 15; i++) {
            System.out.printf("bit[%2d]=%-6d", i, ft.bit[i]);
            if (i % 5 == 0) System.out.println();
        }

        System.out.println("\nRANGE QUERY: Total Spend Jan 05 to Jan 12");
        int p12 = ft.query(12);
        int p4  = ft.query(4);
        int ans = ft.rangeQuery(5, 12);
        System.out.printf("prefix(12) = bit[12]+bit[8] = %d+%d = Rs. %,d%n",
                          ft.bit[12], ft.bit[8], p12);
        System.out.printf("prefix( 4) = bit[ 4] = Rs. %,d%n", p4);
        System.out.printf("sum(5,12) = %,d-%,d = Rs. %,d%n", p12, p4, ans);
        System.out.println("Verification: 1500+600+0+0+3500+0+1100+950 = Rs. "
                           + (1500+600+0+0+3500+0+1100+950) + " (check)");

        System.out.println("\nTime: O(log n) per update & query | Space: O(n)");
        System.out.println("Process finished with exit code 0");
    }
}
