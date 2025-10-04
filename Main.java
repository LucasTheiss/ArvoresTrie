public class Main {
    public static void main(String[] args) {
        ArvoreTrie trie = new ArvoreTrie();

        trie.insert("casa");
        trie.insert("casaco");
        trie.insert("cachorro");
        trie.insert("carro");
        trie.insert("carteira");
        trie.insert("computador");
        trie.insert("compilar");
        trie.insert("compra");


        System.out.println("Buscar 'casa': " + trie.search("casa"));
        System.out.println("Buscar 'casas': " + trie.search("casas"));
        System.out.println("Buscar 'cas': " + trie.search("cas"));


        trie.autoComplete("ca");
        trie.autoComplete("com");
        trie.autoComplete("ba");


        System.out.println("\nRemovendo 'casaco'");
        trie.remove("casaco");


        trie.autoComplete("ca");
    }
}