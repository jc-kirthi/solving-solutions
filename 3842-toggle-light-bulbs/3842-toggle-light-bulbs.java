class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> m=new HashMap<>();
        ArrayList<Integer>r=new ArrayList<>();

        for(int i=0;i<bulbs.size();i++)
        m.put(bulbs.get(i),m.getOrDefault(bulbs.get(i),0)+1);

        for(int k:m.keySet()){
            if(m.get(k)%2!=0)
            r.add(k);
        }
        Collections.sort(r);
         return r;
    }
}