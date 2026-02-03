public class Trie_Questions {
    TrieNode root = new TrieNode();

    void insertUtil(TrieNode root, String word) {
        if (word.length() == 0) {
            root.isTerminal = true;
            return;
        }
        int index = word.charAt(0) - 'A';
        TrieNode child;
        if (root.Children[index] != null) {
            child = root.Children[index];
        } else {
            child = new TrieNode(word.charAt(0));
            root.Children[index] = child;
            root.childcount++;
        }
        insertUtil(child, word.substring(1));
    }

    void insertWord(String word) {
        insertUtil(root, word);
    }



    void lcp(StringBuilder str, StringBuilder[] ans) {
        TrieNode temp = root;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (temp.childcount == 1) {
                ans[0].append(ch);
                int index = ch - 'A';
                temp = temp.Children[index];
            } else {
                break;
            }
            if (temp.isTerminal) break;
        }
    }


    public static void main(String[] args) {
        Trie_Questions obj = new Trie_Questions();
        String[] Prefix = {"CODING", "CODE", "CODEX"};
        for (int i = 0; i < Prefix.length; i++) {
            obj.insertWord(Prefix[i]);
        }
        StringBuilder first = new StringBuilder();
        StringBuilder[] ans = new StringBuilder[1];
        ans[0] = new StringBuilder();
        obj.lcp(first, ans);
        System.out.println(ans[0]);
    }
}


