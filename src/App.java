import java.util.Scanner;
class Trie{
    static class TrieNode{
        TrieNode[] child;
        boolean isLeaf;

        TrieNode(){
            child = new TrieNode[26];
            isLeaf = false;
        }
    }

    private TrieNode root;
    Trie(){
        root = new TrieNode();
    }
    public void insert(String word){
        TrieNode curr = root;

        for(char ch : word.toCharArray()){
           if(curr.child[ch - 'a'] == null){
            TrieNode node = new TrieNode();
            curr.child[ch - 'a'] = node;
           }
           curr = curr.child[ch - 'a'];
        }
        curr.isLeaf = true;
        System.out.println("Inserted");
    }
    public boolean search(String word){
           TrieNode curr = root;
           for(char ch: word.toCharArray()){
              if(curr.child[ch - 'a'] == null){
                 return false;
              }

             curr = curr.child[ch - 'a'];
           }

           return curr.isLeaf;
    }

    public boolean isPrefix(String word){
        TrieNode curr = root;
           for(char ch: word.toCharArray()){
              if(curr.child[ch - 'a'] == null){
                 return false;
              }

             curr = curr.child[ch - 'a'];
           }

           return true;

    }
}

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Scanner sc = new Scanner(System.in);
        int choice;
        Trie trie = new Trie();
        String word;

        while(true){
            System.out.println("\nMenu:");
            System.out.println("1. insert");
            System.out.println("2. search word");
            System.out.println("3. prefix search");
            System.out.print("4. Exit: ");
            choice = sc.nextInt();
            switch(choice){
            case 1:
               System.out.println("Enter Word for insert..");
               word = sc.next();
               trie.insert(word);
               break;
            case 2:
               System.out.println("Enter Word for search..");
               word = sc.next();
               System.out.println(trie.search(word));
               break;
            case 3:
                System.out.println("Enter Word for prefix..");
                word = sc.next();
                System.out.println(trie.isPrefix(word));
                break;
            case 4:
                System.out.println("Exiting...");
                sc.close();
                return;
        }
       }
    }
}
