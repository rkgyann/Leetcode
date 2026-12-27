class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        //Count frequency- adding into map
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        //convert string to character array
        Character[] arr = new Character[s.length()];
        int i;
        for (i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i);
        }

        //custom sorting based on frequency
        //sort by frequency: descending then character ascending
        Arrays.sort(arr, (a, b) -> {
            int freqCompare = Integer.compare(map.get(b),map.get(a));
            if(freqCompare !=0){
                return freqCompare;
            }
            return Character.compare(a,b);
        });
        

        //build answer using String builder
        StringBuilder result = new StringBuilder();
        for (char ch : arr) {
            result.append(ch);
        }

        return result.toString();
    }
}