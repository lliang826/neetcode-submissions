class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean end = false;
}

class PrefixTree {
    private TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode curr = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            int index = c - 'a';
            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }
            curr = curr.children[index];
        }
        curr.end = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;
        curr = findNode(word, curr);
        if (curr == null) {
            return false;
        }
        return curr.end;
    }

    public boolean startsWith(String prefix) {
        TrieNode curr = root;
        return findNode(prefix, curr) != null;
    }

    private TrieNode findNode(String prefix, TrieNode curr) {
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            int index = c - 'a';
            if (curr.children[index] == null) {
                return null;
            } else {
                curr = curr.children[index];
            }
        }
        return curr;
    }
}