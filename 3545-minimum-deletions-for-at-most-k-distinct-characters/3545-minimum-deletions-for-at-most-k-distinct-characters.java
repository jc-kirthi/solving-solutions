class Solution {
    public int minDeletion(String s, int k) {
HashMap<Character, Integer> m = new HashMap<>();
       ;

       for(char c:s.toCharArray())
       m.put(c,m.getOrDefault(c,0)+1);

       if(m.size()<=k)
       return 0;
       else{
         List<Integer> list = new ArrayList<>(m.values());
            Collections.sort(list);

            int deletions = 0;
            int toRemove = m.size() - k;

            for (int i = 0; i < toRemove; i++) 
                deletions += list.get(i);

return deletions;
       }
    }
}