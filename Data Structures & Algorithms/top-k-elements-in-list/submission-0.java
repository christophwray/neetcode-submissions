class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //create a hashmap. 
        Map<Integer, Integer> count = new HashMap<>();
        //cretae a list of integers the size of nums array. 
        List<Integer>[] freq = new List[nums.length + 1];

        //loop though list create an array list for each element
        for (int i = 0; i < freq.length; i++){
            freq[i] = new ArrayList<>();
        }

        //loop through nums and put num (key) with value++ 
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0)+ 1); 
        }

        //
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            freq[entry.getValue()].add(entry.getKey()); 
        }

        int[] res = new int[k]; 
        int index = 0; 

        //looping through the freq array backwards
        for (int i = freq.length - 1; i > 0 && index < k; i--) {
            for(int n : freq[i]){
                res[index++] = n; 
                if (index == k) {
                    return res;
                }
            }
        }
        return res;
    }
}
