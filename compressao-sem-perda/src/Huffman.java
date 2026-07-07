import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {
    public static Resultado comprimir(String texto) {
        Map<Character, Integer> frequencias = calcularFrequencias(texto);
        NoHuffman raiz = construirArvore(frequencias);

        Map<Character, String> codigos = new LinkedHashMap<>();

        if (raiz != null) {
            gerarCodigos(raiz, "", codigos);
        }

        String textoCodificado = codificarTexto(texto, codigos);
        String arvoreTextual = gerarArvoreTextual(raiz);

        return new Resultado(frequencias, codigos, textoCodificado, arvoreTextual);
    }

    private static Map<Character, Integer> calcularFrequencias(String texto) {
        Map<Character, Integer> frequencias = new LinkedHashMap<>();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (!frequencias.containsKey(c)) {
                frequencias.put(c, 1);
            } else {
                frequencias.put(c, frequencias.get(c) + 1);
            }
        }

        return frequencias;
    }

    private static NoHuffman construirArvore(Map<Character, Integer> frequencias) {
        PriorityQueue<NoHuffman> fila = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> entrada : frequencias.entrySet()) {
            fila.add(new NoHuffman(entrada.getKey(), entrada.getValue()));
        }

        if (fila.isEmpty()) {
            return null;
        }

        while (fila.size() > 1) {
            NoHuffman primeiro = fila.poll();
            NoHuffman segundo = fila.poll();

            NoHuffman pai = new NoHuffman('\0',
                    primeiro.frequencia + segundo.frequencia);

            pai.esquerda = primeiro;
            pai.direita = segundo;

            fila.add(pai);
        }

        return fila.poll();
    }

    private static void gerarCodigos(NoHuffman no, String codigoAtual,
                                     Map<Character, String> codigos) {
        if (no == null) {
            return;
        }

        if (no.ehFolha()) {
            if (codigoAtual.length() == 0) {
                codigos.put(no.c, "0");
            } else {
                codigos.put(no.c, codigoAtual);
            }

            return;
        }

        gerarCodigos(no.esquerda, codigoAtual + "0", codigos);
        gerarCodigos(no.direita, codigoAtual + "1", codigos);
    }

    private static String codificarTexto(String texto, Map<Character, String> codigos) {
        StringBuilder textoCodificado = new StringBuilder();

        for (int i = 0; i < texto.length(); i++) {
            textoCodificado.append(codigos.get(texto.charAt(i)));
        }

        return textoCodificado.toString();
    }

    private static String gerarArvoreTextual(NoHuffman raiz) {
        if (raiz == null) {
            return "Arvore vazia";
        }

        StringBuilder resultado = new StringBuilder();
        montarArvoreTextual(raiz, "", resultado);
        return resultado.toString();
    }

    private static void montarArvoreTextual(NoHuffman no, String espaco,
                                            StringBuilder resultado) {
        if (no == null) {
            return;
        }

        resultado.append(espaco);

        if (no.ehFolha()) {
            resultado.append("Folha ");
            resultado.append(no.c);
            resultado.append(" - frequencia ");
            resultado.append(no.frequencia);
            resultado.append("\n");
        } else {
            resultado.append("No interno - frequencia ");
            resultado.append(no.frequencia);
            resultado.append("\n");
        }

        montarArvoreTextual(no.esquerda, espaco + "0 -> ", resultado);
        montarArvoreTextual(no.direita, espaco + "1 -> ", resultado);
    }

    private static class NoHuffman implements Comparable<NoHuffman> {
        private char c;
        private int frequencia;
        private NoHuffman esquerda;
        private NoHuffman direita;

        public NoHuffman(char c, int frequencia) {
            this.c = c;
            this.frequencia = frequencia;
        }

        public boolean ehFolha() {
            return esquerda == null && direita == null;
        }

        @Override
        public int compareTo(NoHuffman outro) {
            return this.frequencia - outro.frequencia;
        }
    }

    public static class Resultado {
        private Map<Character, Integer> frequencias;
        private Map<Character, String> codigos;
        private String textoCodificado;
        private String arvoreTextual;

        public Resultado(Map<Character, Integer> frequencias,
                         Map<Character, String> codigos,
                         String textoCodificado,
                         String arvoreTextual) {
            this.frequencias = frequencias;
            this.codigos = codigos;
            this.textoCodificado = textoCodificado;
            this.arvoreTextual = arvoreTextual;
        }

        public Map<Character, Integer> getFrequencias() {
            return frequencias;
        }

        public Map<Character, String> getCodigos() {
            return codigos;
        }

        public String getTextoCodificado() {
            return textoCodificado;
        }

        public String getArvoreTextual() {
            return arvoreTextual;
        }
    }
}