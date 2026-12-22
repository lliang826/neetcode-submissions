class TrieNode {
    Map<Character, TrieNode> map = new HashMap<>();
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
            if (!curr.map.containsKey(c)) {
                TrieNode next = new TrieNode();
                curr.map.put(c, next);
                curr = next;
            } else {
                curr = curr.map.get(c);
            }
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
            if (!curr.map.containsKey(c)) {
                return null;
            } else {
                curr = curr.map.get(c);
            }
        }
        return curr;
    }
}