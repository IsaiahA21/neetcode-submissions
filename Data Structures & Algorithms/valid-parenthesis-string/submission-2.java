class Solution {
    public boolean checkValidString(String s) {
        // the min possible '(' we can have.
        // A negative left_min means we treated too many wildcards as ')' parentheses, creating more
        // right parentheses than left ones.
        int leftMin = 0;
        int leftMax = 0; // the max possible '(' we can have

        // leftMin is decremented when we see ')' and when '*' can be ')'.
        // leftMax is incremented when we see '(' and when '*' can be '('.

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                leftMin++;
                leftMax++;
            } else if (ch == ')') {
                leftMin--;
                leftMax--;
            }
            else {
                // ch == '*'
                leftMin--;
                leftMax++;
            }
            if (leftMax < 0){
                return false; // we should next see more close than open parenthesis
            }

            if (leftMin < 0){
                // treating a wildcard as ')' made left min <0 
                leftMin = 0; 
            }
        }

        //A valid parenthesis string needs zero unclosed left parentheses at the end, 
        return leftMin == 0;
    }
}
