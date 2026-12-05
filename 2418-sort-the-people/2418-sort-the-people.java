class Solution {
    public String[] sortPeople(String[] names, int[] height) {
        TreeMap<Integer, String> map = new TreeMap<>((a, b) -> Integer.compare(b, a));

        for(int i = 0; i < names.length; i++) {
            map.put(height[i], names[i]);
        }

        int i = 0;

        for(String name : map.values()) {
            names[i] = name;
            i++;
        }

        return names;
    }
}