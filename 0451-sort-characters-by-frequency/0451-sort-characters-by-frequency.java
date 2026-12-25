class Solution {
    HashMap<Character, Integer> map = new HashMap<>();

    public String frequencySort(String s) {
        map.clear();
        freq(s);
        List<Character> list = new ArrayList<>(map.keySet());

        Collections.sort(list, (a, b) -> map.get(b) - map.get(a));

        StringBuilder sb = new StringBuilder();

        for(char x : list) {
            for(int i = 0; i < map.get(x); i++) {
                sb.append(x);
            }
        }

        return sb.toString();
    }

    private void freq(String s) {
        for(char x : s.toCharArray()) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
    }
}