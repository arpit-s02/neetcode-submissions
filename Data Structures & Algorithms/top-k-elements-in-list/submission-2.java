class Pair {
    int num;
    int freq;

    Pair(int num, int freq) {
        this.num = num;
        this.freq = freq;
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.freq - b.freq);
        int[] result = new int[k];
        int count = 0;

        for(int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();
            Pair currentPair = new Pair(num, freq);

            if(count < k) {
                pq.add(currentPair);
                count++;
                continue;
            }

            Pair minFreqPair = pq.element();

            if(minFreqPair.freq < currentPair.freq) {
                pq.remove();
                pq.add(currentPair);
            }
        }

        count = 0;

        while(count < k) {
            result[count] = pq.element().num;
            pq.remove();
            count++;
        }

        return result;
    }
}
