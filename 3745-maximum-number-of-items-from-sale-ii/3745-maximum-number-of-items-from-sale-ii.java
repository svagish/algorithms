class Solution {

    public String print(PriorityQueue<int[]> pq) {
        PriorityQueue<int[]> temp = new PriorityQueue<>(pq);
        StringBuilder sb = new StringBuilder();
        while (!temp.isEmpty()) sb.append(Arrays.toString(temp.poll()) +" ");
        return sb.toString();
    }

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cntF = new int[n + 1];
        for (int[] it : items) cntF[it[0]]++;            

        int[] mult = new int[n + 1];                     
        for (int f = 1; f <= n; f++)
            for (int m = f; m <= n; m += f) mult[f] += cntF[m];

        int[] freeCount = new int[n];
        for (int i = 0; i < n; i++) freeCount[i] = mult[items[i][0]] - 1;   

        
        // pq1 freeCount > 0, smaller price, bigger freeCount
        PriorityQueue<int[]> pq1 = new PriorityQueue<>((a,b)->{
            int pComp = Integer.compare(a[0], b[0]);
            return pComp != 0 ? pComp : Integer.compare(b[1], a[1]);
        }); 

        // pq2 freeCount = 0
        PriorityQueue<int[]> pq2 = new PriorityQueue<>((a, b)-> Integer.compare(a[0], b[0]));  

        for (int i = 0; i < n; i++) {
            if (freeCount[i] > 0) pq1.add(new int[]{items[i][1], freeCount[i]}); // [price, freeCount]  
            else pq2.add(new int[]{items[i][1], 0}); // [price, freeCount]
        }   

        int itemCount = 0;
        // System.out.println("pq1: " + print(pq1));
        // System.out.println("pq2: " + print(pq2));
        // System.out.println("budget: " + budget+ ", itemCount: " + itemCount);
        // System.out.println();

        while (budget > 0 && (!pq1.isEmpty() || !pq2.isEmpty())) {
            if (pq1.isEmpty()) {
                int[] item = pq2.poll();
                int price = item[0];

                if (price > budget) break;

                int take = budget / price;
                budget -= take * price;
                itemCount += take;

                pq2.offer(new int[]{price, 0});

            }
            else if (pq2.isEmpty()) {
                int[] item = pq1.poll();
                int price = item[0];
                int free = item[1];

                if (price > budget) break;

                int take = Math.min(budget / price, free);
                budget -= take * price;
                itemCount += take * 2;
                free -= take;

                if (free == 0) pq2.add(new int[]{price, 0});
                else pq1.add(new int[]{price, free});
            }
            else {
                int[] item1 = pq1.poll();
                int[] item2 = pq2.poll();
                int price1 = item1[0];
                int free1 = item1[1];
                int price2 = item2[0];

                if (price1 > budget && price2 > budget) break;
                
                // System.out.println("price1: " + price1/2.0);
                // System.out.println("price2: " + price2*1.0);

                // freebies better 
                if (price1 <= budget && price1/2.0 < price2*1.0) {
                    // System.out.println("pick from pq1");
                    int take = Math.min(budget / price1, free1);
                    budget -= take * price1;
                    itemCount += take * 2;
                    free1 -= take;

                    if (free1 == 0) pq2.add(new int[]{price1, 0});
                    else pq1.add(new int[]{price1, free1});

                    // put back untouched pq2 entry
                    pq2.add(new int[]{price2, 0});
                }
                // freebie not better
                else if(price2 <= budget) {
                    // System.out.println("pick from pq2");
                    int take = budget / price2;
                    budget -= take * price2;
                    itemCount += take;

                    pq1.offer(new int[]{price1, free1});
                    pq2.offer(new int[]{price2, 0});
                }
            }
            // System.out.println("pq1: " + print(pq1));
            // System.out.println("pq2: " + print(pq2));
            // System.out.println("budget: " + budget+ ", itemCount: " + itemCount);
            // System.out.println();
        }

        return itemCount;
    }
}