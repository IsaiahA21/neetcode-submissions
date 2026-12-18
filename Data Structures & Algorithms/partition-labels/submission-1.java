/**
for each char track its last occurence.

loop over chars:
if (char_end_idx > end){
end = char_end_idx. we need to extend to ensure that this char occurences appears only in 1
substring
}

if(i == end ){
this can be a substring because the characters we have seen all occur in this substring only
res.add(start, end+1)
start = end+1;
}
*/
class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();
        int[] chars = new int[26]; // {cha -> last index}

        // record the last occurence of each char
        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a'] = i;
        }

        // create substrings
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            // extend the size of the substring if a char last occurance is outside the current end
            end = Math.max(end, chars[s.charAt(i) - 'a']);

            // if index equals the end_idx, then this is a valid substring
            if (i == end){
                res.add(end+1 - start);
                start = end+1;
            }

        }
        return res;
    }
}
