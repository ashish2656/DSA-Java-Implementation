class TrieNode {
    char data;
    boolean isTerminal;
    TrieNode[] Children = new TrieNode[26];

    TrieNode() {}

    TrieNode(char ch) {
        data = ch;
        isTerminal = false;
        for (int i = 0; i < 26; i++) {
            Children[i] = null;
        }
    }
}

class TrieDemo {
    TrieNode root = new TrieNode();

    void insertUtil(TrieNode root, String word) {
        if (word.length() == 0) {
            root.isTerminal = true;
            return;
        }

        int index = word.charAt(0) - 'a';   // ✅ FIXED
        TrieNode child;

        if (root.Children[index] != null) {
            child = root.Children[index];
        } else {
            child = new TrieNode(word.charAt(0));
            root.Children[index] = child;
        }

        insertUtil(child, word.substring(1));
    }

    void insertWord(String word) {
        word = word.toLowerCase();          // ✅ SAFETY
        insertUtil(root, word);
    }

    boolean serchUtil(TrieNode root, String word) {
        if (word.length() == 0) {
            return root.isTerminal;
        }

        int index = word.charAt(0) - 'a';   // ✅ FIXED
        TrieNode child;

        if (root.Children[index] != null) {
            child = root.Children[index];
        } else {
            return false;
        }

        return serchUtil(child, word.substring(1));
    }

    boolean serchInTrie(String word) {
        word = word.toLowerCase();          // ✅ SAFETY
        return serchUtil(root, word);
    }
}

public class TRIE {
    public static void main(String[] args) {

        TrieDemo T = new TrieDemo();

        // 🔥 Worst-case / complex test cases
        T.insertWord("abcdefghijklmnopqrstuvwxyz");
        T.insertWord("bcdefghijklmnopqrstuvwxyza");
        T.insertWord("cdefghijklmnopqrstuvwxyzab");
        T.insertWord("defghijklmnopqrstuvwxyzabc");
        T.insertWord("efghijklmnopqrstuvwxyzabcd");
        T.insertWord("fghijklmnopqrstuvwxyzabcde");
        T.insertWord("ghijklmnopqrstuvwxyzabcdef");
        T.insertWord("hijklmnopqrstuvwxyzabcdefg");
        T.insertWord("ijklmnopqrstuvwxyzabcdefgh");
        T.insertWord("jklmnopqrstuvwxyzabcdefghi");
        T.insertWord("klmnopqrstuvwxyzabcdefghij");
        T.insertWord("lmnopqrstuvwxyzabcdefghijk");
        T.insertWord("mnopqrstuvwxyzabcdefghijkl");
        T.insertWord("nopqrstuvwxyzabcdefghijklm");
        T.insertWord("opqrstuvwxyzabcdefghijklmn");
        T.insertWord("pqrstuvwxyzabcdefghijklmno");
        T.insertWord("qrstuvwxyzabcdefghijklmnop");
        T.insertWord("rstuvwxyzabcdefghijklmnopq");
        T.insertWord("stuvwxyzabcdefghijklmnopqr");
        T.insertWord("tuvwxyzabcdefghijklmnopqrs");
        T.insertWord("uvwxyzabcdefghijklmnopqrst");
        T.insertWord("vwxyzabcdefghijklmnopqrstu");
        T.insertWord("wxyzabcdefghijklmnopqrstuv");
        T.insertWord("xyzabcdefghijklmnopqrstuvw");
        T.insertWord("yzabcdefghijklmnopqrstuvwx");
        T.insertWord("zabcdefghijklmnopqrstuvwxy");

        // ✅ Tests
        System.out.println(T.serchInTrie("abcdefghijklmnopqrstuvwxyz")); // true
        System.out.println(T.serchInTrie("mnopqrst"));                   // true
        System.out.println(T.serchInTrie("abcdefzz"));                   // false
    }
}