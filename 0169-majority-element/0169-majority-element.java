class Solution {
    public int majorityElement(int[] nums) {
// Solution 1 Brute Force :

        // int Threshold = nums.length/2;

        // for(int entry : nums){
        //     int frequency=0;
        

        // for (int element:nums){
        //     if( element==entry){
        //         frequency++ ;
        //     }

        //     if( frequency> Threshold){
        //         return entry;
        //  }
        
        // }

        // }return  -1;


// Solution 2 : Hashmap :

//         int threshold = nums.length/2;
//         HashMap<Integer, Integer> frequency= new HashMap<>();
//         for(int entry:nums){
//             int NewFrequency=frequency.getOrDefault(entry,0)+1;
//                     frequency.put(entry,NewFrequency);

                    
//         if (NewFrequency>threshold){
//             return entry;

//         } 

//         }
// return -1;



// Solution 3 : Hashmap with extra space :


// int n = nums.length/2;
// HashMap<Integer , Integer> map = new HashMap<>();
// for(int i :nums){
//     map.put(i, map.getOrDefault(i,0)+1);

// }
// for (int i: map.keySet()){
//     if(map.get(i)>n){
//         return i;
//     }
// }

// return -2;


//Solution 4 : Easiest but not efficient 

// Arrays.sort(nums);
// return nums[nums.length/2];


// Solution 5: Moores Voting Algorithm : Best Optimal Soln 

    int candidate = nums[0];
    int frequency=0;
     
for (int i : nums ){

if (frequency==0){
        candidate=i;
    }

    if (i==candidate){
        frequency++;

    }else {
        frequency--;

    }
} return candidate;



    }
}