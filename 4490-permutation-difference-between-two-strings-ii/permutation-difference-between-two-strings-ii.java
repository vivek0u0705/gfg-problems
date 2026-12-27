class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,List<Integer>> hm1=new HashMap<>();
        HashMap<Character,List<Integer>> hm2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!hm1.containsKey(ch)){
                hm1.put(ch,new ArrayList<>());
            }
            hm1.get(ch).add(i);
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(!hm2.containsKey(ch)){
                hm2.put(ch,new ArrayList<>());
            }
            hm2.get(ch).add(i);
        }
        long x=0;
        for(int i=0;i<26;i++){
            char ch=(char)(i+97);
            if(!hm1.containsKey(ch)) continue;
            List<Integer> l1=hm1.get(ch);
            List<Integer> l2=hm2.get(ch);
            for(int j=0;j<l1.size();j++){
                x+=Math.abs(l1.get(j)-l2.get(j));
            }
        }
    return x;
    }
}