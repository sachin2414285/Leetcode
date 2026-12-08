class BrowserHistory {
    Deque<String>curr;
    Deque<String>forword;
    public BrowserHistory(String homepage) {
          curr =new ArrayDeque<>();
          forword =new ArrayDeque<>();
          curr.push(homepage);
    }
    public void visit(String url) {
        curr.push(url);
        while(!forword.isEmpty()){
            forword.pop();
        }
    }   
    public String back(int steps) {
     while(steps>0){
        if(curr.size()>1){
            String top=curr.pop();
            forword.push(top);
        }
        else{
            break;
        }
        steps--;
     }   
     return curr.peek();
    }
    
    public String forward(int steps) {
        while(steps>0){
            if(forword.size()>0){
                String topforword=forword.pop();
                curr.push(topforword);
            }
            else{
                break;
            }
            steps--;
        }
    return curr.peek();
}
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */