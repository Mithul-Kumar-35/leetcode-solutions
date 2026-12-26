class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        TreeSet<Integer> s = new TreeSet<>();
        for (int bulb : bulbs) {
            if (!s.add(bulb)) {
                s.remove(bulb);
            }
        }
        
        return new ArrayList<>(s);
    }
}
