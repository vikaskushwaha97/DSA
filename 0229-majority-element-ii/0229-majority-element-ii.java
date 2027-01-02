class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int threshold = nums.length/3;
        int frequency=0;
        ArrayList <Integer> list= new ArrayList<>();

        HashMap<Integer,Integer> map= new HashMap<>();
        for (int num : nums ){
            frequency=0;
            map.put(num, map.getOrDefault(num,0)+1);  

        }
        for(int i :map.keySet()){
            if(map.get(i)>threshold ){
                list.add(i);
            }
        }
        return list;
    }
}