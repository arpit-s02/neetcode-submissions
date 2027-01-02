class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0) return false;

        HashMap<Integer, Integer> cards = new HashMap<>();
        Arrays.sort(hand);

        for(int card : hand) {
            cards.put(card, cards.getOrDefault(card, 0) + 1);
        }

        for(int card : hand) {
            if(cards.getOrDefault(card, 0) == 0) continue;

            for(int num = card; num < card + groupSize; num++) {
                int remaining = cards.getOrDefault(num, 0);
                if(remaining == 0) return false;

                cards.put(num, remaining - 1);
            }
        }

        return true;
    }
}
