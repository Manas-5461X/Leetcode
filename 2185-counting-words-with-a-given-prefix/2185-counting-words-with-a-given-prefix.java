class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int count = 0;
    }

    TrieNode root = new TrieNode();

    public int prefixCount(String[] words, String pref) {
        
        for(int i = 0; i < words.length; i++){
            insert(root, words[i]);
        }

        return startsWith(root, pref);
    }

    private void insert(TrieNode root, String word){
        TrieNode curr = root;

        for(int i = 0; i < word.length(); i++){
            int index = word.charAt(i) - 'a';

            if(curr.children[index] == null){
                curr.children[index] = new TrieNode();
            }

            curr = curr.children[index];
            curr.count++;
        }
    }

    private int startsWith(TrieNode root, String pref){
        TrieNode curr = root;

        for(int i = 0; i < pref.length(); i++){
            int index = pref.charAt(i) - 'a';

            if(curr.children[index] == null){
                return 0;
            }

            curr = curr.children[index];
        }

        return curr.count;
    }
}