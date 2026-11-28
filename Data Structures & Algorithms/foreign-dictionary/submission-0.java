class Solution {
    Set<Character> res;
    Set<Character> visiting;
    HashMap<Character, Set<Character>> adj;

    public String foreignDictionary(String[] words) {
        res = new LinkedHashSet<>();

        adj = new HashMap<>();
        // initialize the adjacency list with all chars in alien dict
        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
            }
        }

        // Discover edges - can we build an adjency List?
        for (int i = 1; i < words.length; i++) {
            String word_a = words[i - 1];
            String word_b = words[i];
            // checking for prefix where the second word is a prefix of the word word
            if (word_a.startsWith(word_b) && word_a.length() > word_b.length()) {
                return "";
            }
            int minLen = Math.min(word_a.length(), word_b.length());
            for (int j = 0; j < minLen; j++) {
                char a = word_a.charAt(j);
                char b = word_b.charAt(j);
                if (a != b) {
                    adj.get(a).add(b);
                    break;
                }
            }
        }

        // detect cycle
        visiting = new HashSet<>();
        for (char c : adj.keySet()) {
            if (hasCycle(c)) {
                return "";
            }
        }

        StringBuilder res_word = new StringBuilder();
        for (char c : res){
            res_word.append(c);
        }
        res_word.reverse();

        return res_word.toString();
    }

    public boolean hasCycle(char c) {
        if (visiting.contains(c)) {
            return true;
        }
        visiting.add(c); // choose

        // explore
        for (Character nei : adj.get(c)) {
            if (hasCycle(nei))
                return true;
        }
        // post order DFS
        res.add(c);
        // remove its dependencies
        adj.get(c).clear();
        visiting.remove(c); // prune

        return false;
    }
}
