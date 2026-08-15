class Solution {
    public int evalRPN(String[] tokens) 
    {
        Stack<Integer> stack=new Stack<>();
        for(String s:tokens)
        {
            if (s.matches("-?\\d+"))
            stack.push(Integer.parseInt(s));
            else if(s.equals("*"))
            {
                int x=stack.pop() * stack.pop();
                stack.push(x);
            }
            else if(s.equals("+"))
            {
                int x=stack.pop() + stack.pop();
                stack.push(x);
            }
            else if(s.equals("-"))
            {
                int x=stack.pop();
                int y=stack.pop();
                stack.push(y-x);
            }
            else if(s.equals("/"))
            {
                int x=stack.pop();
                int y=stack.pop();
                stack.push(y/x);
            }
        }
        return stack.pop();
    }
}
