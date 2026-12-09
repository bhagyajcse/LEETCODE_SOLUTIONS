class MyQueue {
    List<Integer> st1=new ArrayList<>();
    List<Integer> st2=new ArrayList<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
        st1.add(x);
    }
    
    public int pop() {
        if(st2.isEmpty()){
            while(!st1.isEmpty()){
                st2.add(st1.remove(st1.size()-1));
            }
        }
        return st2.remove(st2.size()-1);
    }
    
    public int peek() {
        if(st2.isEmpty()){
            while(!st1.isEmpty()){
                st2.add(st1.remove(st1.size()-1));
            }
        }
        return st2.get(st2.size()-1);
    }
    
    public boolean empty() {
        return st1.isEmpty() && st2.isEmpty();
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