class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
         boolean[] isOn = new boolean[101];
        
        // Toggle the state for each bulb in the list
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        // Collect bulbs that remain on (naturally sorted in ascending order)
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}