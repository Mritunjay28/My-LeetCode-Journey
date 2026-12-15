class StockSpanner {
    int count=0;
    List<Integer> nums;
    Stack<Integer> stack;
    public StockSpanner() {
        nums= new ArrayList<>();
        count=0;
        stack = new Stack<>();
    }
    
    public int next(int price) {
        nums.add(price);
        if(stack.isEmpty()){
            stack.push(count);
            count++;
            return 1;
        }
        while(!stack.isEmpty() && nums.get(stack.peek()) <=price ){
            stack.pop();
        }
        int x = count+1;
        if(!stack.isEmpty()) x=count - stack.peek();
        stack.push(count);
        count++;
        return x;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */