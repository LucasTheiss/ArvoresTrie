public class ArvoreTrie {
    private final TrieNode raiz;

    public ArvoreTrie() {
        raiz = new TrieNode();
    }

    private int charToI(char c) {
        return c - 'a';
    }

    public void insert(String palavra) {
        palavra = palavra.toLowerCase();
        TrieNode atual = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            int idx = charToI(palavra.charAt(i));
            if (atual.filhos[idx] == null) {
                atual.filhos[idx] = new TrieNode();
            }
            atual = atual.filhos[idx];
        }
        atual.fimDePalavra = true;
    }

    public boolean search(String palavra) {
        palavra = palavra.toLowerCase();
        TrieNode atual = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            int idx = charToI(palavra.charAt(i));
            if (atual.filhos[idx] == null) return false;
            atual = atual.filhos[idx];
        }
        return atual.fimDePalavra; // a arvore pode ter acabado sem ter encontrado a palavra inteira
    }

    public boolean remove(String palavra) {
        return removeHelper(raiz, palavra.toLowerCase(), 0);
    }

    private boolean removeHelper(TrieNode no, String palavra, int depth) {
        if (no == null) return false;

        if (depth == palavra.length()) {
            if (!no.fimDePalavra) return false; // chegou ao fim e não encontrou a palavra
            no.fimDePalavra = false; // caso tenha encontrado, desmarca o nó como o fim de uma palavra
            return empty(no); // se não tiver filhos, pode ser removido de fato
        }

        int idx = charToI(palavra.charAt(depth));
        if (removeHelper(no.filhos[idx], palavra, depth + 1)) {
            no.filhos[idx] = null;
            return !no.fimDePalavra && empty(no);
        }
        return false;
    }

    private boolean empty(TrieNode no) {
        for (int i = 0; i < 26; i++) {
            if (no.filhos[i] != null) return false;
        }
        return true;
    }

    public void autoComplete(String prefixo) {
        prefixo = prefixo.toLowerCase();
        TrieNode atual = raiz;
        for (int i = 0; i < prefixo.length(); i++) {
            int idx = charToI(prefixo.charAt(i));
            if (atual.filhos[idx] == null) {
                System.out.println("Nenhuma sugestão encontrada para '" + prefixo + "'");
                return;
            }
            atual = atual.filhos[idx];
        }
        System.out.println("Sugestões para '" + prefixo + "':");
        dfs(atual, prefixo);
    }

    private void dfs(TrieNode no, String palavra) {
        if (no.fimDePalavra) {
            System.out.println(" - " + palavra);
        }
        for (int i = 0; i < 26; i++) {
            if (no.filhos[i] != null) {
                char c = (char) ('a' + i);
                dfs(no.filhos[i], palavra + c);
            }
        }
    }
}