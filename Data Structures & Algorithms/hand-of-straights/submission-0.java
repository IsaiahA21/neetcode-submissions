/**
from walking through it with Gemini
sort. look at the smallest, then see if we can have find its adjency till we reach could size.
hmm can we use a map. {Integer: freq}


also, we can if groupsize =4, then we need modulus 4 elements
*/
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        if (n % groupSize != 0) {
            return false;
        }
        Arrays.sort(hand);
        Map<Integer, Integer> freqs = new HashMap<>();
        for (int h : hand) {
            freqs.put(h, freqs.getOrDefault(h, 0) + 1);
        }

        // we start at the smallest and we need to find its adjent else we return false
        for (int i = 0; i < n; i++) {
            int len = 0;
            int ele = hand[i];

            // we cant  find the next value (meaning it being used and removed)
            if (!freqs.containsKey(ele)) {
                continue;
            }

            while (len < groupSize) {
                // can we find the next value
                if (!freqs.containsKey(ele)) {
                    return false;
                }
                if (freqs.get(ele) == 1) {
                    freqs.remove(ele);
                } else {
                    freqs.put(ele, freqs.get(ele) - 1);
                }

                // the next element must be +1 num
                ele++;

                // the size of the group
                len++;
            }
        }
        return true;
    }
}
