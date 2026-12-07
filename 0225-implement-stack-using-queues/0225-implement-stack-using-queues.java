
class MyStack {
    List<Integer> Q=new ArrayList<>();

    public MyStack() {

    }

    public void push(int x) {

        int n = Q.size();

        Q.add(x);

        for(int i = 0; i < n; i++) {
            Q.add(Q.remove(0));
        }
    }

    public int pop() {
        return Q.remove(0);
    }

    public int top() {
        return Q.get(0);
    }

    public boolean empty() {
        return Q.isEmpty();
    }
}


/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */