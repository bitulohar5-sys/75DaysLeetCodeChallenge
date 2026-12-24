/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
class Solution {
    public NestedInteger deserialize(String s) {

        // Case 1: Input is a single integer
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }

        Stack<NestedInteger> stack = new Stack<>();

        int num = 0;
        int sign = 1;
        boolean parsingNumber = false;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (c == '[') {
                stack.push(new NestedInteger());

            } else if (c == '-') {
                sign = -1;

            } else if (Character.isDigit(c)) {

                num = num * 10 + (c - '0');
                parsingNumber = true;

            } else if (c == ',' || c == ']') {

                if (parsingNumber) {
                    stack.peek().add(
                        new NestedInteger(sign * num)
                    );

                    num = 0;
                    sign = 1;
                    parsingNumber = false;
                }

                if (c == ']') {
                    NestedInteger current = stack.pop();

                    if (!stack.isEmpty()) {
                        stack.peek().add(current);
                    } else {
                        return current;
                    }
                }
            }
        }

        return null;
    }
}