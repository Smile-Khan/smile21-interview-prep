QUESTION: 20. Valid Parentheses
LINK: https://leetcode.com/problems/valid-parentheses/description/

class Solution {

    private static final Map<Character, Character> PAIRS = Map.of(
        ')', '(',
        '}', '{',
        ']', '['
    );

    public boolean isValid(String s) {
        if((s.length() & 1) == 1)
        {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);

            Character expectedOpen = PAIRS.get(ch);

            if(expectedOpen == null)
            {
                stack.push(ch);
            }
            else 
            {
                if(stack.isEmpty() || stack.pop() != expectedOpen)
                {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

// Interview Ready:

class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '[')
            {
                stack.push(ch);
            }

            else 
            {
                if(stack.isEmpty())
                {
                    return false;
                }
                char top = stack.peek();
                if((ch == ')' && top == '(') ||
                (ch == '}' && top == '{') || 
                (ch == ']' && top == '['))
                {
                    stack.pop();
                }
                else
                {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}