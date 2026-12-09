class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n=asteroids.length;
        Deque<Integer> st=new ArrayDeque<>();
        for(int ast : asteroids){
            if(ast>0){
                st.push(ast);
            }
            else{
                if(st.isEmpty()){
                    st.push(ast);
                }
                else if(!st.isEmpty() && st.peek()<0){
                    st.push(ast);
                }
                else{
                    boolean dest=false;
                    while(!st.isEmpty() && st.peek()>0 && ast<0){
                        if(st.peek()<-ast){
                            st.pop();
                            continue;
                        }
                        else if( st.peek()>-ast){
                            dest=true;
                            break;
                        }
                        else{
                            st.pop();
                            dest=true;
                            break;
                        }
                    }
                    if(!dest){
                        st.push(ast);
                    }
                }
            }
        }
        int[] ans= new int[st.size()];
        for(int i=ans.length-1;i>=0;i--){
            ans[i]=st.pop();
        }
        return ans;
    }
}