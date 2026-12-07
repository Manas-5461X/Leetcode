class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
        int count = 0;
    }

    TrieNode root = new TrieNode();

    public String longestCommonPrefix(String[] strs) {
        TrieNode curr = root ;
        for(int i = 0; i < strs.length; i++) {
            insert(strs[i]);
        }

        for(int i = 0; i < strs[0].length(); i++) {
            if(curr.count != 1 || curr.isEnd) {
                return strs[0].substring(0, i);
            }
            curr = curr.children[strs[0].charAt(i) - 'a'];
        }

        return strs[0];
    }

    public void insert(String word) {
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if(curr.children[index] == null) {
                curr.children[index] = new TrieNode();
                curr.count++;
            }

            curr = curr.children[index];
        }
        curr.isEnd = true;
    }
}