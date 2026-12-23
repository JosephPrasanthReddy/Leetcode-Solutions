class Solution {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        HashMap<String,Integer> x=new HashMap<>();
        HashMap<String,Integer> q=new HashMap<>();
        int len=s.length()/k;
        for(int i=0;i<k;i++)
        {
            String y=s.substring(len*i,len*i+len);
            if(x.containsKey(y))
            {
                x.put(y,x.get(y)+1);
            }
            else
            {
                x.put(y,1);
            }
            String r=t.substring(len*i,len*i+len);
            if(q.containsKey(r))
            {
                q.put(r,q.get(r)+1);
            }
            else
            {
                q.put(r,1);
            }
        }
        return x.equals(q);
    }
}