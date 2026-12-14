class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();
        for (String s : strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String sortedS = new String(c);
            anagramMap.putIfAbsent(sortedS, new ArrayList<>());
            anagramMap.get(sortedS).add(s);
        }

        return new ArrayList<>(anagramMap.values());
    }
}
