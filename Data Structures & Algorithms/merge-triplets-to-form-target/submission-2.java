class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] good_triplets = new boolean[3]; // stores which index in target we have have found the values for.

        
        for (int[] tri : triplets){
            // exclude values that are bigger than target[i] cause they cant be used to get to target
            if (tri[0] > target[0] || tri[1] > target[1] ||tri[2] > target[2] ){
                // skip
                continue;
            }

            // check if any of the values match a value in target
            for (int i =0; i< 3; i++){
                if (tri[i] == target[i]){
                    good_triplets[i] = true; // store the index that we found the value of
                }
            }
        }

        return good_triplets[0] && good_triplets[1] && good_triplets[2];
    }
}
