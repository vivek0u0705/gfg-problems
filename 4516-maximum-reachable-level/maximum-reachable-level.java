class Solution {
    public int maxLevel(int x, int fr, int sr, int t) {
        while(true){
            if(x<70 && t>=fr){
                x+=1;
                t-=fr;
            }
            else if(x>=70 && t>=sr){
                x+=1;
                t-=sr;
            }
            else break;
        }
    if(x>=100) return 100;
    return x;
    }
}