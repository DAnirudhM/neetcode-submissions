class MyStack {
    private Queue<Integer> queue;
    private Queue<Integer> queue2;
    public MyStack() {
        this.queue = new LinkedList<>();
        this.queue2 = new LinkedList<>();
    }
    
    public void push(int x) {
   // 1. Add the new element to the empty queue (queue2)
    queue2.offer(x);
    
    // 2. Move all existing elements from queue to queue2
    // This puts the older elements BEHIND the new one
    while (!queue.isEmpty()) {
        queue2.offer(queue.poll());
    }
    
    // 3. Swap the names so 'queue' is always our main stack holder
    Queue<Integer> temp = queue;
    queue = queue2;
    queue2 = temp;
    }

    public int pop() {
        if (queue.isEmpty()) return -1;
        return queue.poll();
    }

    public int top() {
        if (queue.isEmpty()) return -1;
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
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