
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] r=new int[2];
        Map<Integer, Integer> a = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            if (a.containsKey(target - numbers[i])) {
                r[0]= a.get(target - numbers[i])+1;
                r[1]=i+1;
                break;
            }
            a.put(numbers[i], i);
        }
        
        return r;
    }
}
