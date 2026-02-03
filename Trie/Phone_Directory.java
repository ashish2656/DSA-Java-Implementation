import java.util.Vector;


public class Phone_Directory {
    static class TrieDemo {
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
            }

            insertUtil(child, word.substring(1));

        }

        void insertWord(String word) {
            insertUtil(root, word);
        }
    }

    public static void main(String[] args)
    {
          Vector<String> Vec = new Vector<>();
          Vec.add("coding");
          Vec.add("ninja");
          Vec.add("code");
          Vec.add("coly");
          Vec.add("codded");
           String Pre = "cod";
          TrieDemo T = new TrieDemo();
        for (int i = 0; i < Vec.size(); i++) {

      String str = Vec.get(i);
      T.insertWord(str);
        }



    }

}
