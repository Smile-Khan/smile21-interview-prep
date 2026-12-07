QUESTION: 232. Implement Queue using Stacks
LINK: https://leetcode.com/problems/implement-queue-using-stacks/description/

class MyQueue {

    private final Deque<Integer> inStack;
    private final Deque<Integer> outStack;

    public MyQueue() {
        this.inStack = new ArrayDeque<>();
        this.outStack = new ArrayDeque<>();
    }
    
    public void push(int x) {
        inStack.push(x);
    }
    
    public int pop() {
        shiftStacks();
        return outStack.pop();
    }
    
    public int peek() {
        shiftStacks();
        return outStack.peek();
    }
    
    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }
    private void shiftStacks()
    {
        if(outStack.isEmpty())
        {
            while(!inStack.isEmpty())
            {
                while(!inStack.isEmpty())
                {
                    outStack.push(inStack.pop());
                }
            }
        }
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */