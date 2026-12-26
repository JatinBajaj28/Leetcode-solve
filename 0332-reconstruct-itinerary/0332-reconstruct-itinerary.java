class Solution {
    Map<String,List<String>>mp=new HashMap<>();
    List<String>ans=new ArrayList<>();
    public List<String> findItinerary(List<List<String>> tickets) {
        ///adjancey list euler path 
        //ddirected graph from to
        for(List<String>x:tickets){
            String x1=x.get(0);
            String x2=x.get(1);
            //directed hai graph
            mp.putIfAbsent(x1,new ArrayList<>());
            mp.get(x1).add(x2);
        }
        for(String x:mp.keySet()){
            Collections.sort(mp.get(x), Collections.reverseOrder());
        }
        dfs("JFK");
        Collections.reverse(ans);
        return ans;
        
        
    }
    void dfs(String x){
        List<String>b=mp.get(x);
        while(b!=null && !b.isEmpty()){
            String y=b.remove(b.size()-1);
            dfs(y);




        }
        ans.add(x);
    }
}