/**
Mental notes
DP cause the question says min num of operations. this is simialr to min cost, which is a tirigger
that this problem is likely a DP. And 2d dp cause but string impact the subproblem

the choices are:
insert or not
delete or not
replace or not.

the not is done cause either the char match or this operation doesnt help.


the answer at the end is the min ops to get to the end of w2.
1. dp[i][j] is the min ops to this char.

so my chouces are
1. if match: i++, j++. ops is 0
2. insert, delete, replace

recursive combienes the choices
if match:
dp[i][j] = 0 + dfs(i+1, j+1)
else:
dp[i][j] = min(different operations). we try the ops and see if they give an answer and if so return
and compare


------------------------------
we aren't actually modifying the word1 string, we are just moving the pointer relative to the
orignal string Exactly! You have hit the nail on the head. We are not modifying the original strings
at all. Instead, we are using the pointers ( and ) to track our sub-problem state within the
recursion or the dynamic programming grid.

Think of the pointers as logical boundaries:

The sub-problem at cache[i][j] simply asks: "What is the minimum number of operations to transform
the suffix of word1 starting at index into the suffix of word2 starting at index
?"
By incrementing the pointers, we are logically shrinking the sub-problem (moving from the current
character to the remaining characters). When we conceptually "insert," "delete," or "replace," we
are just deciding which sub-problem to solve next.
*/

class Solution {
    int w1_len, w2_len;
    Integer[][] memo;
    String word1;
    String word2;

    public int minDistance(String word1, String word2) {
        this.word1 = word1;
        this.word2 = word2;
        w1_len = word1.length();
        w2_len = word2.length();

        memo = new Integer[w1_len + 1][w2_len + 1]; // +1 base the empty strings base cases

        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        /* base cases*/

        // reach end of word2
        if (j == w2_len) {
            // we delete all the chars of w1
            return w1_len - i;
        }
        // reach end of word1
        if (i == w1_len) {
            // we insert all the remaining chars of w2
            return w2_len - j;
        }

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        if (word1.charAt(i) == word2.charAt(j)) {
            memo[i][j] = dfs(i + 1, j + 1);
            return memo[i][j];
        }

        /* else*/
        // simulate insert at i
        int insert = dfs(i, j + 1); // we compare this w1 char to the next w2 char
        // simulate delete char at i
        int delete =
            dfs(i + 1, j); // move to the next char in w1 and compare it to the current w2 char.

        // simulate inserting w2 char into w1 at char i.
        int replace = dfs(i + 1, j + 1); // like the matching op, but it takes 1 operation
        memo[i][j] = Math.min(replace, Math.min(insert, delete)) + 1;

        return memo[i][j];
    }
}
